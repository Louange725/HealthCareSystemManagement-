package com.healthcare.management.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name="medical_records")
public class MedicalRecord {
 @Id
 @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 @ManyToOne(optional=false)
 @JoinColumn(name="patient_id") private User patient;
 @ManyToOne(optional=false)
 @JoinColumn(name="doctor_id") private Doctor doctor;
 @Column(nullable=false, length=4000) private String diagnosis;
 @Column(length=4000) private String prescription;
 @Column(nullable=false) private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public User getPatient(){return patient;}
 public void setPatient(User v){patient=v;}
 public Doctor getDoctor(){return doctor;}
 public void setDoctor(Doctor v){doctor=v;}
 public String getDiagnosis(){return diagnosis;}
 public void setDiagnosis(String v){diagnosis=v;}
 public String getPrescription(){return prescription;}
 public void setPrescription(String v){prescription=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
