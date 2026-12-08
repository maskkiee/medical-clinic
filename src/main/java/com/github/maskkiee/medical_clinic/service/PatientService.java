package com.github.maskkiee.medical_clinic.service;

import com.github.maskkiee.medical_clinic.dto.ChangePasswordCommand;
import com.github.maskkiee.medical_clinic.dto.PatientCommand;
import com.github.maskkiee.medical_clinic.dto.PatientDto;
import com.github.maskkiee.medical_clinic.exceptions.PatientAlreadyExistsException;
import com.github.maskkiee.medical_clinic.model.Patient;
import com.github.maskkiee.medical_clinic.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {
    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public PatientDto add(PatientCommand command) {
        if (patientRepository.existsByEmail(command.email())) {
            throw new PatientAlreadyExistsException(command.email());
        }
        Patient patient = new Patient(
                command.email(), command.password(), command.idCardNo(),
                command.firstName(), command.lastName(),
                command.phoneNumber(), command.birthDate());
        return toDto(patientRepository.save(patient));
    }

    public List<PatientDto> findAll() {
        return patientRepository.findAll().stream().map(this::toDto).toList();
    }

    public Optional<PatientDto> findByEmail(String email) {
        return patientRepository.findByEmail(email).map(this::toDto);
    }

    public Optional<PatientDto> update(String email, PatientCommand command) {
        return patientRepository.findByEmail(email).map(existing -> {
            existing.changeProfile(command.idCardNo(), command.firstName(), command.lastName(),
                    command.phoneNumber(), command.birthDate());
            return toDto(patientRepository.save(existing));
        });
    }

    public Optional<PatientDto> changePassword(String email, ChangePasswordCommand command) {
        return patientRepository.findByEmail(email).map(existing -> {
            existing.changePassword(command.newPassword());
            return toDto(patientRepository.save(existing));
        });
    }

    public boolean delete(String email) {
        return patientRepository.delete(email);
    }

    public PatientDto toDto(Patient patient) {
        return new PatientDto(patient.getEmail(),
                patient.getIdCardNo(),
                patient.getFirstName(),
                patient.getLastName(),
                patient.getPhoneNumber(),
                patient.getBirthDate());
    }
}
