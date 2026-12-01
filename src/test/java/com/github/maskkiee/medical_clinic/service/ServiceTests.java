package com.github.maskkiee.medical_clinic.service;

import com.github.maskkiee.medical_clinic.exceptions.PatientAlreadyExistsException;
import com.github.maskkiee.medical_clinic.model.Patient;
import com.github.maskkiee.medical_clinic.repository.InMemoryPatientRepository;
import com.github.maskkiee.medical_clinic.support.TestSupports;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ServiceTests {
    private final InMemoryPatientRepository repository = new InMemoryPatientRepository();
    private final PatientService service = new PatientService(repository);

    @Test
    void addsPatientToRepository() {
        Patient patient = TestSupports.patientAnna();

        service.addPatient(patient);

        assertThat(repository.findAll()).hasSize(1);
        assertThat(repository.findAll().get(0)).isEqualTo(patient);
    }

    @Test
    void throwsExceptionIfEmailAlreadyExists() {
        Patient patient = TestSupports.patientAnna();

        service.addPatient(patient);

        assertThatThrownBy(() -> service.addPatient(patient))
                .isInstanceOf(PatientAlreadyExistsException.class)
                .hasMessageContaining(patient.getEmail());
    }
}
