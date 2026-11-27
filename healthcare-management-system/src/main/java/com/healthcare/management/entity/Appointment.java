package com.healthcare.management.entity;
import com.healthcare.management.enums.AppointmentStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="appointments")
public class Appointment {
 @Id
 @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;

 @ManyToOne(optional=false)
 @JoinColumn(name="patient_id")
 private User patient;

 @ManyToOne(optional=false)
 @JoinColumn(name="doctor_id")
 private Doctor doctor;

 @Column(nullable=false)
 private LocalDateTime appointmentTime;

 @Enumerated(EnumType.STRING)
 @Column(nullable=false)
 private AppointmentStatus status=AppointmentStatus.REQUESTED;

 private String reason;
 public Long getId(){return id;}
 public User getPatient(){return patient;}
 public void setPatient(User v){patient=v;}
 public Doctor getDoctor(){return doctor;}
 public void setDoctor(Doctor v){doctor=v;}
 public LocalDateTime getAppointmentTime(){return appointmentTime;}
 public void setAppointmentTime(LocalDateTime v){appointmentTime=v;}
 public AppointmentStatus getStatus(){return status;}
 public void setStatus(AppointmentStatus v){status=v;}
 public String getReason(){return reason;}
 public void setReason(String v){reason=v;}
}
