package com.github.maskkiee.medical_clinic.model;

import com.github.maskkiee.medical_clinic.support.TestSupports;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PatientTests {

    @Test
    public void testPatientCreation() {
        Patient patient = TestSupports.patientAnna();

        assertThat(patient.getFirstName()).isEqualTo(TestSupports.patientAnna().getFirstName());
        assertThat(patient.getEmail()).isEqualTo(TestSupports.patientAnna().getEmail());
    }

    @Test
    public void testPatientToStringNotIncludePasswordAndIdCardNo() {
        Patient patient = TestSupports.patientAnna();

        assertThat(patient.toString()).doesNotContain(patient.getPassword());
        assertThat(patient.toString()).doesNotContain(patient.getIdCardNo());
    }
}
