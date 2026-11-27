package com.healthcare.management.dto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
public record MedicalRecordRequest(@NotNull Long patientId, @NotBlank String diagnosis, String prescription) {}
