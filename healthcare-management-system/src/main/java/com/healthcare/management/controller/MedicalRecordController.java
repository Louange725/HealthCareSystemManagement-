package com.healthcare.management.controller;
import com.healthcare.management.dto.MedicalRecordRequest;
import com.healthcare.management.entity.MedicalRecord;
import com.healthcare.management.repository.*;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/medical-records")
public class MedicalRecordController {
 private final MedicalRecordRepository records;
 private final UserRepository users;
 private final DoctorRepository doctors;
 public MedicalRecordController(MedicalRecordRepository r,UserRepository u,DoctorRepository d){records=r;users=u;doctors=d;}

 @PostMapping
 @PreAuthorize("hasRole('DOCTOR')")
 public MedicalRecord create(@Valid @RequestBody MedicalRecordRequest req,Authentication auth){
  var doctor=doctors.findAll().stream().filter(d->d.getUser().getEmail().equals(auth.getName())).findFirst().orElseThrow();
  MedicalRecord r=new MedicalRecord();r.setPatient(users.findById(req.patientId()).orElseThrow());r.setDoctor(doctor);r.setDiagnosis(req.diagnosis());r.setPrescription(req.prescription());return records.save(r);
 }
 @GetMapping("/mine")
 @PreAuthorize("hasRole('PATIENT')")
 public List<MedicalRecord> mine(Authentication auth){var u=users.findByEmail(auth.getName()).orElseThrow();return records.findByPatientId(u.getId());}

 @GetMapping("/patient/{patientId}")
 @PreAuthorize("hasAnyRole('ADMIN','DOCTOR','NURSE')")
 public List<MedicalRecord> byPatient(@PathVariable Long patientId){return records.findByPatientId(patientId);}
}
