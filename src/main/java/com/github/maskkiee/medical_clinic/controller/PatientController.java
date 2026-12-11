package com.github.maskkiee.medical_clinic.controller;

import com.github.maskkiee.medical_clinic.dto.ChangePasswordCommand;
import com.github.maskkiee.medical_clinic.dto.PatientCommand;
import com.github.maskkiee.medical_clinic.dto.PatientDto;
import com.github.maskkiee.medical_clinic.exceptions.PatientAlreadyExistsException;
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
    public ResponseEntity<PatientDto> findByEmail(@PathVariable String email) {
        return patientService.findByEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PatientDto> add(@Valid @RequestBody PatientCommand command) {
        PatientDto created = patientService.add(command);
        return ResponseEntity.created(URI.create("/patients/" + created.email()))
                .body(created);
    }

    @PutMapping("/{email}")
    public ResponseEntity<PatientDto> update(@PathVariable String email,
                                             @Valid @RequestBody PatientCommand command) {
        return patientService.update(email, command)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{email}/password")
    public ResponseEntity<PatientDto> changePassword(@PathVariable String email,
                                                     @Valid @RequestBody ChangePasswordCommand command) {
        return patientService.changePassword(email, command)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{email}")
    public ResponseEntity<Void> delete(@PathVariable String email) {
        return patientService.delete(email)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    @ExceptionHandler(PatientAlreadyExistsException.class)
    public ResponseEntity<String> handleAlreadyExists(PatientAlreadyExistsException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    }
}
