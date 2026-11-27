package com.healthcare.management.repository;
import com.healthcare.management.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;
public interface AppointmentRepository extends JpaRepository<Appointment,Long> {
 boolean existsByDoctorIdAndAppointmentTime(Long doctorId, LocalDateTime time);
 List<Appointment> findByPatientId(Long patientId);
 List<Appointment> findByDoctorUserId(Long userId);
}
