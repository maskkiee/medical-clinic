package com.github.maskkiee.medical_clinic.service;

import com.github.maskkiee.medical_clinic.dto.ChangePasswordCommand;
import com.github.maskkiee.medical_clinic.dto.PatientCommand;
import com.github.maskkiee.medical_clinic.dto.PatientDto;
import com.github.maskkiee.medical_clinic.exceptions.MedicalClinicError;
import com.github.maskkiee.medical_clinic.exceptions.MedicalClinicException;
import com.github.maskkiee.medical_clinic.mapper.PatientMapper;
import com.github.maskkiee.medical_clinic.model.Patient;
import com.github.maskkiee.medical_clinic.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {
    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    public PatientService(PatientRepository patientRepository, PatientMapper patientMapper) {
        this.patientRepository = patientRepository;
        this.patientMapper = patientMapper;
    }

    public PatientDto add(PatientCommand command) {
        if (patientRepository.existsByEmail(command.email())) {
            throw new MedicalClinicException(MedicalClinicError.PATIENT_ALREADY_EXISTS,
                    "Patient with this email already exists");
        }
        Patient patient = new Patient(
                command.email(), command.password(), command.idCardNo(),
                command.firstName(), command.lastName(),
                command.phoneNumber(), command.birthDate());
        return patientMapper.toDto(patientRepository.save(patient));
    }

    public List<PatientDto> findAll() {
        return patientRepository.findAll().stream().map(patientMapper::toDto).toList();
    }

    public Optional<PatientDto> findByEmail(String email) {
        return patientRepository.findByEmail(email).map(patientMapper::toDto);
    }

    public PatientDto update(String email, PatientCommand command) {
        Patient existing = requireByEmail(email);
        existing.changeProfile(command.firstName(), command.lastName(),
                command.phoneNumber(), command.birthDate());
        return patientMapper.toDto(patientRepository.save(existing));
    }

    public PatientDto changePassword(String email, ChangePasswordCommand command) {
        Patient existing = requireByEmail(email);
        existing.changePassword(command.newPassword());
        return patientMapper.toDto(patientRepository.save(existing));
    }

    public void delete(String email) {
        Patient existing = requireByEmail(email);
        patientRepository.delete(existing);
    }

    private Patient requireByEmail(String email) {
        return patientRepository.findByEmail(email)
                .orElseThrow(() -> new MedicalClinicException(MedicalClinicError.PATIENT_NOT_FOUND,
                        "Patient not found"));
    }
}