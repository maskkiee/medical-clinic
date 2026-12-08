package com.github.maskkiee.medical_clinic.dto;

import java.time.LocalDate;

public record PatientCommand(String email,
                             String password,
                             String idCardNo,
                             String firstName,
                             String lastName,
                             String phoneNumber,
                             LocalDate birthDate) {
}
