package com.github.maskkiee.medical_clinic.model;

import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@ToString
@RequiredArgsConstructor
public class Patient {
    @NonNull
    private String email;
    @NonNull
    @ToString.Exclude
    private String password;
    @NonNull
    @ToString.Exclude
    private String idCardNo;
    @NonNull
    private String firstName;
    @NonNull
    private String lastName;
    @NonNull
    private String phoneNumber;
    @NonNull
    private final LocalDate birthDate;
}
