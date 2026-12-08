package com.github.maskkiee.medical_clinic.repository;

import com.github.maskkiee.medical_clinic.model.Patient;

import java.util.List;
import java.util.Optional;

public interface PatientRepository {
    Patient save(Patient patient);

    Optional<Patient> findByEmail(String email);

    boolean existsByEmail(String email);

    List<Patient> findAll();

    boolean delete(String email);
}
