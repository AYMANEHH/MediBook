package com.medibook.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.medibook.enums.*;

@Entity
@Table(name = "roles")
public class RoleEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "name", nullable = false, length = 50)
    private Role name;

    @Column(name = "description", columnDefinition = "text")
    private String description;

    public Long getId() { return id; }
    public Role getName() { return name; }
    public void setName(Role value) { this.name = value; }
    public String getDescription() { return description; }
    public void setDescription(String value) { this.description = value; }
}
