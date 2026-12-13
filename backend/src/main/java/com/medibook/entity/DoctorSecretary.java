package com.medibook.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;

@Entity
@Table(name = "doctor_secretaries")
@IdClass(DoctorSecretary.Key.class)
public class DoctorSecretary {
    public record Key(Long doctor, Long secretary) implements java.io.Serializable {}

    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "secretary_id")
    private Secretary secretary;

    @org.hibernate.annotations.CreationTimestamp
    @Column(name = "assigned_at", nullable = false)
    private Instant assignedAt;

    public Doctor getDoctor() { return doctor; }
    public void setDoctor(Doctor value) { this.doctor = value; }
    public Secretary getSecretary() { return secretary; }
    public void setSecretary(Secretary value) { this.secretary = value; }
    public Instant getAssignedAt() { return assignedAt; }
}
