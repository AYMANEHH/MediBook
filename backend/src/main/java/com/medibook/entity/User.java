package com.medibook.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;
import java.util.*;
import com.medibook.enums.*;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotBlank
    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @NotBlank
    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Email
    @NotBlank
    @Column(name = "email", nullable = false, length = 255)
    private String email;

    @com.fasterxml.jackson.annotation.JsonIgnore
    @NotBlank
    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @NotBlank
    @Column(name = "phone", nullable = false, length = 30)
    private String phone;

    @Column(name = "enabled", nullable = false)
    private boolean enabled = true;

    @org.hibernate.annotations.CreationTimestamp
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @org.hibernate.annotations.UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @OneToMany(mappedBy = "user")
    private Set<UserRole> memberships = new HashSet<>();

    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String value) { this.firstName = value; }
    public String getLastName() { return lastName; }
    public void setLastName(String value) { this.lastName = value; }
    public String getEmail() { return email; }
    public void setEmail(String value) { this.email = value; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String value) { this.passwordHash = value; }
    public String getPhone() { return phone; }
    public void setPhone(String value) { this.phone = value; }
    public boolean getEnabled() { return enabled; }
    public void setEnabled(boolean value) { this.enabled = value; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public UserRole assign(RoleEntity role) {
        var membership = new UserRole();
        membership.setUser(this);
        membership.setRole(role);
        memberships.add(membership);
        return membership;
    }

    public Set<Role> roles() {
        return memberships.stream().map(m -> m.getRole().getName()).collect(java.util.stream.Collectors.toUnmodifiableSet());
    }
}
