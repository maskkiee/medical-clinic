package com.github.maskkiee.medical_clinic.dto;

import jakarta.validation.constraints.NotBlank;

public record ChangePasswordCommand(
        @NotBlank(message = "New password is required")
        String newPassword) {
}
