package com.medibook.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;


@Entity
@Table(name = "user_roles")
@IdClass(UserRole.Key.class)
public class UserRole {
    public record Key(Long user, Long role) implements java.io.Serializable {}

    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "role_id")
    private RoleEntity role;

    public User getUser() { return user; }
    public void setUser(User value) { this.user = value; }
    public RoleEntity getRole() { return role; }
    public void setRole(RoleEntity value) { this.role = value; }
}
