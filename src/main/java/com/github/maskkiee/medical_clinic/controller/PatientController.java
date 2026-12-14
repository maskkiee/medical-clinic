package com.github.maskkiee.medical_clinic.controller;

import com.github.maskkiee.medical_clinic.dto.ChangePasswordCommand;
import com.github.maskkiee.medical_clinic.dto.PatientCommand;
import com.github.maskkiee.medical_clinic.dto.PatientDto;
import com.github.maskkiee.medical_clinic.exceptions.MedicalClinicError;
import com.github.maskkiee.medical_clinic.exceptions.MedicalClinicException;
import com.github.maskkiee.medical_clinic.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {
    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping
    public List<PatientDto> findAll() {
        return patientService.findAll();
    }

    @GetMapping("/{email}")
    public PatientDto findByEmail(@PathVariable String email) {
        return patientService.findByEmail(email)
                .orElseThrow(() -> new MedicalClinicException(MedicalClinicError.PATIENT_NOT_FOUND,
                        "Patient not found"));
    }

    @PostMapping
    public ResponseEntity<PatientDto> add(@Valid @RequestBody PatientCommand command) {
        PatientDto created = patientService.add(command);
        return ResponseEntity.created(URI.create("/patients/" + created.email()))
                .body(created);
    }

    @PutMapping("/{email}")
    public PatientDto update(@PathVariable String email, @Valid @RequestBody PatientCommand command) {
        return patientService.update(email, command);
    }

    @PatchMapping("/{email}/password")
    public PatientDto changePassword(@PathVariable String email,
                                     @Valid @RequestBody ChangePasswordCommand command) {
        return patientService.changePassword(email, command);
    }

    @DeleteMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String email) {
        patientService.delete(email);
    }
}