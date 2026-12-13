package com.medibook.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;
import java.util.*;

@Entity
@Table(name = "audit_logs")
public class AuditLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "user_id")
    private User user;

    @NotBlank
    @Column(name = "action", nullable = false, length = 100)
    private String action;

    @NotBlank
    @Column(name = "entity_type", nullable = false, length = 100)
    private String entityType;

    @Column(name = "entity_id", nullable = false)
    private Long entityId;

    @org.hibernate.annotations.JdbcTypeCode(org.hibernate.type.SqlTypes.JSON)
    @Column(name = "details")
    private Map<String,Object> details;

    @org.hibernate.annotations.CreationTimestamp
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    public Long getId() { return id; }
    public User getUser() { return user; }
    public void setUser(User value) { this.user = value; }
    public String getAction() { return action; }
    public void setAction(String value) { this.action = value; }
    public String getEntityType() { return entityType; }
    public void setEntityType(String value) { this.entityType = value; }
    public Long getEntityId() { return entityId; }
    public void setEntityId(Long value) { this.entityId = value; }
    public Map<String,Object> getDetails() { return details; }
    public void setDetails(Map<String,Object> value) { this.details = value; }
    public Instant getCreatedAt() { return createdAt; }
}
