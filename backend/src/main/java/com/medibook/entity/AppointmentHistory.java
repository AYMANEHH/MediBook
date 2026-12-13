package com.medibook.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;
import com.medibook.enums.*;

@Entity
@Table(name = "appointment_history")
public class AppointmentHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "appointment_id")
    private Appointment appointment;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "changed_by")
    private User changedBy;

    @NotBlank
    @Column(name = "action", nullable = false, length = 50)
    private String action;

    @Enumerated(EnumType.STRING)
    @Column(name = "old_status", length = 30)
    private AppointmentStatus oldStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "new_status", nullable = false, length = 30)
    private AppointmentStatus newStatus;

    @Column(name = "old_start_datetime")
    private Instant oldStartDatetime;

    @Column(name = "new_start_datetime", nullable = false)
    private Instant newStartDatetime;

    @Column(name = "old_end_datetime")
    private Instant oldEndDatetime;

    @Column(name = "new_end_datetime", nullable = false)
    private Instant newEndDatetime;

    @Column(name = "reason", columnDefinition = "text")
    private String reason;

    @org.hibernate.annotations.CreationTimestamp
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    public Long getId() { return id; }
    public Appointment getAppointment() { return appointment; }
    public void setAppointment(Appointment value) { this.appointment = value; }
    public User getChangedBy() { return changedBy; }
    public void setChangedBy(User value) { this.changedBy = value; }
    public String getAction() { return action; }
    public void setAction(String value) { this.action = value; }
    public AppointmentStatus getOldStatus() { return oldStatus; }
    public void setOldStatus(AppointmentStatus value) { this.oldStatus = value; }
    public AppointmentStatus getNewStatus() { return newStatus; }
    public void setNewStatus(AppointmentStatus value) { this.newStatus = value; }
    public Instant getOldStartDatetime() { return oldStartDatetime; }
    public void setOldStartDatetime(Instant value) { this.oldStartDatetime = value; }
    public Instant getNewStartDatetime() { return newStartDatetime; }
    public void setNewStartDatetime(Instant value) { this.newStartDatetime = value; }
    public Instant getOldEndDatetime() { return oldEndDatetime; }
    public void setOldEndDatetime(Instant value) { this.oldEndDatetime = value; }
    public Instant getNewEndDatetime() { return newEndDatetime; }
    public void setNewEndDatetime(Instant value) { this.newEndDatetime = value; }
    public String getReason() { return reason; }
    public void setReason(String value) { this.reason = value; }
    public Instant getCreatedAt() { return createdAt; }
}
