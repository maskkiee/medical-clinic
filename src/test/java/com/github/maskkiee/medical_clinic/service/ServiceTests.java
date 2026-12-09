package com.github.maskkiee.medical_clinic.service;

import com.github.maskkiee.medical_clinic.dto.PatientCommand;
import com.github.maskkiee.medical_clinic.exceptions.PatientAlreadyExistsException;
import com.github.maskkiee.medical_clinic.mapper.PatientMapper;
import com.github.maskkiee.medical_clinic.model.Patient;
import com.github.maskkiee.medical_clinic.repository.InMemoryPatientRepository;
import com.github.maskkiee.medical_clinic.support.TestSupports;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ServiceTests {
//    private final InMemoryPatientRepository repository = new InMemoryPatientRepository();
//    private final PatientService service = new PatientService(repository, mapper);
//
//    private PatientCommand commandFor(Patient patient) {
//        return new PatientCommand(patient.getEmail(), patient.getPassword(),
//                patient.getIdCardNo(), patient.getFirstName(), patient.getLastName(),
//                patient.getPhoneNumber(), patient.getBirthDate());
//    }
//
//    @Test
//    void addsPatientToRepository() {
//        PatientCommand command = commandFor(TestSupports.patient());
//
//        service.add(command);
//
//        assertThat(repository.findAll()).hasSize(1);
//        assertThat(repository.findAll().get(0).getEmail()).isEqualTo(command.email());
//    }
//
//    @Test
//    void throwsExceptionIfEmailAlreadyExists() {
//        PatientCommand command = commandFor(TestSupports.patient());
//
//        service.add(command);
//
//        assertThatThrownBy(() -> service.add(command))
//                .isInstanceOf(PatientAlreadyExistsException.class)
//                .hasMessageContaining(command.email());
//    }
//
//    @Test
//    void changesPassword() {
//        PatientCommand command = commandFor(TestSupports.patient());
//
//    }
}
