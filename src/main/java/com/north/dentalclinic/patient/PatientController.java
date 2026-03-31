package com.north.dentalclinic.patient;

import com.north.dentalclinic.shared.dto.PatientDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/patients")
@RequiredArgsConstructor
@Tag(name = "Patient Management", description = "Endpoints for managing patients")
@SecurityRequirement(name = "bearerAuth")
public class PatientController {
    private final PatientService patientService;

    @GetMapping
    @PreAuthorize("hasRole('CLINIC_ADMIN') or hasRole('DENTIST') or hasRole('STAFF')")
    @Operation(summary = "Get all patients for the current tenant")
    public ResponseEntity<List<PatientDto>> getAllPatients() {
        return ResponseEntity.ok(patientService.getAllPatients());
    }

    @PostMapping
    @PreAuthorize("hasRole('CLINIC_ADMIN') or hasRole('STAFF')")
    @Operation(summary = "Create a new patient record")
    public ResponseEntity<PatientDto> createPatient(@RequestBody PatientDto patientDto) {
        return ResponseEntity.ok(patientService.createPatient(patientDto));
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('PATIENT')")
    @Operation(summary = "Get my patient profile")
    public ResponseEntity<PatientDto> getMyProfile(@RequestParam Long userId) {
        // In real scenario, extract userId from SecurityContext
        return ResponseEntity.ok(patientService.getPatientByUserId(userId));
    }
}
