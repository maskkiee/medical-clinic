package com.github.maskkiee.medical_clinic.support;

import com.github.maskkiee.medical_clinic.model.Patient;

import java.time.LocalDate;

public class TestSupports {

    public static Patient customPatient(String email, String password, String idCardNo, String firstName, String lastName, String phoneNumber, LocalDate birthDate) {
        return Patient.builder()
                .email(email)
                .password(password)
                .idCardNo(idCardNo)
                .firstName(firstName)
                .lastName(lastName)
                .phoneNumber(phoneNumber)
                .birthDate(birthDate)
                .build();
    }

    public static Patient patientAnna() {
        return Patient.builder()
                .email("anna.kowalska@example.com")
                .password("Tajne#2026")
                .idCardNo("ABC123456")
                .firstName("Anna")
                .lastName("Kowalska")
                .phoneNumber("600100200")
                .birthDate(LocalDate.of(1990, 5, 12))
                .build();
    }
}
