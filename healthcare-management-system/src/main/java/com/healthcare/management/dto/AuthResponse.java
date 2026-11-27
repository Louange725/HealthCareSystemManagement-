package com.healthcare.management.dto;
public record AuthResponse(String token, String tokenType, Long userId, String fullName, String email, String role) {}
