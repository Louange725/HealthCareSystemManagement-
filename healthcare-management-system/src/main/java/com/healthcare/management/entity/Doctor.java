package com.healthcare.management.entity;
import jakarta.persistence.*;

@Entity
@Table(name="doctors")
public class Doctor {
 @Id
 @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;

 @OneToOne(optional=false)
 @JoinColumn(name="user_id", unique=true) private User user;
 @ManyToOne
 @JoinColumn(name="department_id")
 private Department department;
 private String specialization;
 private String phone;
 public Long getId(){return id;}
 public User getUser(){return user;}
 public void setUser(User v){user=v;}
 public Department getDepartment(){return department;}
 public void setDepartment(Department v){department=v;}
 public String getSpecialization(){return specialization;}
 public void setSpecialization(String v){specialization=v;}
 public String getPhone(){return phone;}
 public void setPhone(String v){phone=v;}
}
