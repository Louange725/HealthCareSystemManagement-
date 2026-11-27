package com.healthcare.management.controller;
import com.healthcare.management.entity.Doctor;
import com.healthcare.management.repository.DoctorRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {
 private final DoctorRepository repo;
 public DoctorController(DoctorRepository repo){this.repo=repo;}

 @GetMapping
 public List<Doctor> all(){return repo.findAll();}

 @GetMapping("/{id}")
 public Doctor one(@PathVariable Long id){return repo.findById(id).orElseThrow();}

 @PostMapping
 @PreAuthorize("hasRole('ADMIN')")
 public Doctor create(@RequestBody Doctor d){return repo.save(d);}
}
