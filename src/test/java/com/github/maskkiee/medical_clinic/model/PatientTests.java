package com.github.maskkiee.medical_clinic.model;

import com.github.maskkiee.medical_clinic.exceptions.InvalidPasswordException;
import com.github.maskkiee.medical_clinic.support.TestSupports;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PatientTests {
//
//    @Test
//    public void testPatientCreation() {
//        Patient patient = TestSupports.patient();
//
//        assertThat(patient.getFirstName()).isEqualTo(TestSupports.patient().getFirstName());
//        assertThat(patient.getEmail()).isEqualTo(TestSupports.patient().getEmail());
//    }
//
//    @Test
//    public void testPatientToStringExcludePasswordAndIdCardNo() {
//        Patient patient = TestSupports.patient();
//
//        assertThat(patient.toString()).doesNotContain(patient.getPassword());
//        assertThat(patient.toString()).doesNotContain(patient.getIdCardNo());
//    }
//
//    @Test
//    void rejectsBlankPassword() {
//        assertThatThrownBy(() -> TestSupports.patientBuilder().password(" ").build())
//                .isInstanceOf(InvalidPasswordException.class)
//                .hasMessageContaining("Invalid password: ");
//    }
}
