package com.github.maskkiee.medical_clinic.mapper;

import com.github.maskkiee.medical_clinic.dto.PatientDto;
import com.github.maskkiee.medical_clinic.model.Patient;
import org.mapstruct.Mapper;

@Mapper (componentModel = "spring")
public interface PatientMapper {
    PatientDto toDto(Patient patient);
}
