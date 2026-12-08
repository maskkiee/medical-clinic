package com.github.maskkiee.medical_clinic.exceptions;

public class InvalidPasswordException extends RuntimeException {
    public InvalidPasswordException(String password) {
        super("Invalid password: " + password);
    }
}
