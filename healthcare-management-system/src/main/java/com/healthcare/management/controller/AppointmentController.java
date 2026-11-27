package com.healthcare.management.controller;
import com.healthcare.management.dto.AppointmentRequest;
import com.healthcare.management.entity.Appointment;
import com.healthcare.management.enums.*;
import com.healthcare.management.repository.*;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/appointments")
public class AppointmentController {
 private final AppointmentRepository appointments;
 private final UserRepository users;
 private final DoctorRepository doctors;
 public AppointmentController(AppointmentRepository a,UserRepository u,DoctorRepository d){appointments=a;users=u;doctors=d;
 }
 @PostMapping
 @PreAuthorize("hasRole('PATIENT')")
 public Appointment request(@Valid @RequestBody AppointmentRequest req,Authentication auth){
  var patient=users.findByEmail(auth.getName()).orElseThrow(); var doctor=doctors.findById(req.doctorId()).orElseThrow();
  if(appointments.existsByDoctorIdAndAppointmentTime(doctor.getId(),req.appointmentTime())) throw new IllegalArgumentException("Doctor already has an appointment at this time");
  Appointment a=new Appointment();a.setPatient(patient);a.setDoctor(doctor);a.setAppointmentTime(req.appointmentTime());a.setReason(req.reason());return appointments.save(a);
 }
 @GetMapping("/mine")
 @PreAuthorize("hasRole('PATIENT')")
 public List<Appointment> mine(Authentication auth){var u=users.findByEmail(auth.getName()).orElseThrow();return appointments.findByPatientId(u.getId());}

 @GetMapping("/doctor/mine")
 @PreAuthorize("hasRole('DOCTOR')")
 public List<Appointment> doctorMine(Authentication auth){var u=users.findByEmail(auth.getName()).orElseThrow();return appointments.findByDoctorUserId(u.getId());}

 @PatchMapping("/{id}/status")
 @PreAuthorize("hasAnyRole('ADMIN','DOCTOR','RECEPTIONIST')") public Appointment status(@PathVariable Long id,@RequestParam AppointmentStatus status){
  Appointment a=appointments.findById(id).orElseThrow();a.setStatus(status);return appointments.save(a);
 }
 @GetMapping @PreAuthorize("hasAnyRole('ADMIN','DOCTOR','NURSE','RECEPTIONIST')") public List<Appointment> all(){return appointments.findAll();}
}
