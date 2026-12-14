package com.github.maskkiee.medical_clinic.controller;

import com.github.maskkiee.medical_clinic.dto.ChangePasswordCommand;
import com.github.maskkiee.medical_clinic.dto.PatientCommand;
import com.github.maskkiee.medical_clinic.dto.PatientDto;
import com.github.maskkiee.medical_clinic.exceptions.MedicalClinicError;
import com.github.maskkiee.medical_clinic.exceptions.MedicalClinicException;
import com.github.maskkiee.medical_clinic.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@Tag(name = "Patients", description = "Patient registry: find, add, change and remove patients")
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

    @Operation(summary = "Find patient by email")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Patient found"),
            @ApiResponse(responseCode = "404", description = "No patient with this email",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    })
    @GetMapping("/{email}")
    public PatientDto findByEmail(@PathVariable String email) {
        return patientService.findByEmail(email)
                .orElseThrow(() -> new MedicalClinicException(MedicalClinicError.PATIENT_NOT_FOUND,
                        "Patient not found"));
    }

    @Operation(summary = "Add a patient")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Patient added"),
            @ApiResponse(responseCode = "400", description = "Invalid fields or body is not JSON",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "409", description = "A patient with this email already exists",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    })
    @PostMapping
    public ResponseEntity<PatientDto> add(@Valid @RequestBody PatientCommand command) {
        PatientDto created = patientService.add(command);
        return ResponseEntity.created(URI.create("/patients/" + created.email()))
                .body(created);
    }

    @Operation(summary = "Change patient profile")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Patient changed"),
            @ApiResponse(responseCode = "400", description = "Invalid fields or body is not JSON",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "404", description = "No patient with this email",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    })
    @PutMapping("/{email}")
    public PatientDto update(@PathVariable String email, @Valid @RequestBody PatientCommand command) {
        return patientService.update(email, command);
    }

    @Operation(summary = "Change the password")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Password changed"),
            @ApiResponse(responseCode = "400", description = "Missing or blank new password",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "404", description = "No patient with this email",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    })
    @PatchMapping("/{email}/password")
    public PatientDto changePassword(@PathVariable String email,
                                     @Valid @RequestBody ChangePasswordCommand command) {
        return patientService.changePassword(email, command);
    }

    @Operation(summary = "Remove a patient")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Patient removed"),
            @ApiResponse(responseCode = "404", description = "No patient with this email",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    })
    @DeleteMapping("/{email}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String email) {
        patientService.delete(email);
    }
}