package com.github.maskkiee.medical_clinic.model;

import com.github.maskkiee.medical_clinic.exceptions.MedicalClinicError;
import com.github.maskkiee.medical_clinic.exceptions.MedicalClinicException;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "patients")
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private String email;
    @ToString.Exclude
    @Column(nullable = false)
    private String password;
    @ToString.Exclude
    @Column(nullable = false)
    private String idCardNo;
    @Column(nullable = false)
    private String firstName;
    @Column(nullable = false)
    private String lastName;
    @Column(nullable = false)
    private String phoneNumber;
    @Column(nullable = false)
    private LocalDate birthDate;

    public Patient(String email, String password, String idCardNo,
                   String firstName, String lastName,
                   String phoneNumber, LocalDate birthDate) {
        requireValidPassword(password);
        requireNonBlank(email, "Email");
        requireNonBlank(idCardNo, "idCardNo");
        requireNonBlank(firstName, "firstName");
        requireNonBlank(lastName, "lastName");
        requireNonBlank(phoneNumber, "phoneNumber");
        if (birthDate == null) {
            throw new IllegalArgumentException("Birth date cannot be null");
        }
        this.email = email;
        this.password = password;
        this.idCardNo = idCardNo;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.birthDate = birthDate;
    }

    public void changePassword(String newPassword) {
        requireValidPassword(newPassword);
        this.password = newPassword;
    }

    public void changeProfile(String firstName, String lastName,
                              String phoneNumber, LocalDate birthDate) {
            requireNonBlank(firstName, "firstName");
            requireNonBlank(lastName, "lastName");
            requireNonBlank(phoneNumber, "phoneNumber");
            if (birthDate == null) {
                throw new IllegalArgumentException("Birth date cannot be null");
            }
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.birthDate = birthDate;
    }

    private static void requireValidPassword(String password) {
        boolean valid = password != null && !password.isBlank();
        if (!valid) {
            throw new MedicalClinicException(MedicalClinicError.INVALID_PASSWORD,
                    "Password cannot be blank");
        }
    }

    private static void requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank");
        }
    }
}