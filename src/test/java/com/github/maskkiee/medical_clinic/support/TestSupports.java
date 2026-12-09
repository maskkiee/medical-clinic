package com.github.maskkiee.medical_clinic.support;

import com.github.maskkiee.medical_clinic.model.Patient;

import java.time.LocalDate;

public class TestSupports {

    public static Patient patient() {
        return patientBuilder().build();
    }

    public static PatientBuilder patientBuilder() {
        return new PatientBuilder();
    }

    public static final class PatientBuilder {

        private String email = "anna.kowalska@example.com";
        private String password = "Tajne#2026";
        private String idCardNo = "ABC123456";
        private String firstName = "Anna";
        private String lastName = "Kowalska";
        private String phoneNumber = "600100200";
        private LocalDate birthDate = LocalDate.of(1990, 5, 12);

        private PatientBuilder() {
        }

        public PatientBuilder email(String email) {
            this.email = email;
            return this;
        }

        public PatientBuilder password(String password) {
            this.password = password;
            return this;
        }

        public PatientBuilder idCardNo(String idCardNo) {
            this.idCardNo = idCardNo;
            return this;
        }

        public PatientBuilder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public PatientBuilder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public PatientBuilder phoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        public PatientBuilder birthDate(LocalDate birthDate) {
            this.birthDate = birthDate;
            return this;
        }

        public Patient build() {
            return new Patient(email, password, idCardNo,
                    firstName, lastName, phoneNumber, birthDate);
        }
    }

}
