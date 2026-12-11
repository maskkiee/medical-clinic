package com.github.maskkiee.medical_clinic.exceptions;

public class PatientAlreadyExistsException extends RuntimeException {
    public PatientAlreadyExistsException(String email) {
        super("Patient with the same email already exists: " + email);
    }
}
