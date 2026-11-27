package com.healthcare.management.dto;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
public record AppointmentRequest(@NotNull Long doctorId, @NotNull @Future LocalDateTime appointmentTime,
 @NotBlank String reason) {}
