package com.healthcare.management.controller;
import com.healthcare.management.entity.Department;
import com.healthcare.management.repository.DepartmentRepository;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
 private final DepartmentRepository repo;
 public DepartmentController(DepartmentRepository repo){this.repo=repo;}

 @GetMapping
 public List<Department> all(){return repo.findAll();}

 @PostMapping
 @PreAuthorize("hasRole('ADMIN')")
 public Department create(@Valid @RequestBody Department d){return repo.save(d);}

 @PutMapping("/{id}")
 @PreAuthorize("hasRole('ADMIN')")
 public Department update(@PathVariable Long id,@RequestBody Department d){Department x=repo.findById(id).orElseThrow();x.setName(d.getName());x.setDescription(d.getDescription());return repo.save(x);}

 @DeleteMapping("/{id}")
 @PreAuthorize("hasRole('ADMIN')")
 public void delete(@PathVariable Long id){repo.deleteById(id);}
}
