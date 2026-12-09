package com.github.maskkiee.medical_clinic.repository;

import com.github.maskkiee.medical_clinic.model.Patient;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryPatientRepository implements PatientRepository {
    private final Map<String, Patient> patients = new HashMap<>();

    @Override
    public synchronized Patient save(Patient patient) {
        patients.put(patient.getEmail(), patient);
        return patient;
    }

    @Override
    public synchronized Optional<Patient> findByEmail(String email) {
        return Optional.ofNullable(patients.get(email));
    }

    @Override
    public synchronized boolean existsByEmail(String email) {
        return patients.containsKey(email);
    }

    public synchronized List<Patient> findAll() {
        return List.copyOf(patients.values());
    }

    @Override
    public synchronized boolean delete(String email) {
        return patients.remove(email) != null;
    }
}