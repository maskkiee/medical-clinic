package com.github.maskkiee.medical_clinic.main;

import com.github.maskkiee.medical_clinic.model.Patient;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Patient patient = new Patient(
                "anna.kowalska@example.com",
                "Tajne#2026",
                "ABC123456",
                "Anna",
                "Kowalska",
                "600100200",
                LocalDate.of(1990, 5, 12));

        System.out.println(patient);
    }
}
