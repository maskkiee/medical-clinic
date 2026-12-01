package com.github.maskkiee.medical_clinic.service;

import com.github.maskkiee.medical_clinic.exceptions.PatientAlreadyExistsException;
import com.github.maskkiee.medical_clinic.model.Patient;
import com.github.maskkiee.medical_clinic.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    private final PatientRepository patientRepository;
    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public void addPatient(Patient patient) {
        if (patientRepository.existsByEmail(patient.getEmail())) {
            throw new PatientAlreadyExistsException(patient.getEmail());
        }
        patientRepository.save(patient);
    }

    public List<Patient> findAll(){
        return patientRepository.findAll();
    }
}
