package com.medibook.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;

@Entity
@Table(name = "notifications")
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "appointment_id")
    private Appointment appointment;

    @NotBlank
    @Column(name = "type", nullable = false, length = 50)
    private String type;

    @NotBlank
    @Column(name = "channel", nullable = false, length = 30)
    private String channel;

    @NotBlank
    @Column(name = "title", nullable = false, length = 255)
    private String title;

    @NotBlank
    @Column(name = "message", nullable = false, columnDefinition = "text")
    private String message;

    @NotBlank
    @Column(name = "status", nullable = false, length = 30)
    private String status;

    @Column(name = "is_read", nullable = false)
    private boolean isRead;

    @Column(name = "sent_at")
    private Instant sentAt;

    @org.hibernate.annotations.CreationTimestamp
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    public Long getId() { return id; }
    public User getUser() { return user; }
    public void setUser(User value) { this.user = value; }
    public Appointment getAppointment() { return appointment; }
    public void setAppointment(Appointment value) { this.appointment = value; }
    public String getType() { return type; }
    public void setType(String value) { this.type = value; }
    public String getChannel() { return channel; }
    public void setChannel(String value) { this.channel = value; }
    public String getTitle() { return title; }
    public void setTitle(String value) { this.title = value; }
    public String getMessage() { return message; }
    public void setMessage(String value) { this.message = value; }
    public String getStatus() { return status; }
    public void setStatus(String value) { this.status = value; }
    public boolean getIsRead() { return isRead; }
    public void setIsRead(boolean value) { this.isRead = value; }
    public Instant getSentAt() { return sentAt; }
    public void setSentAt(Instant value) { this.sentAt = value; }
    public Instant getCreatedAt() { return createdAt; }
}
