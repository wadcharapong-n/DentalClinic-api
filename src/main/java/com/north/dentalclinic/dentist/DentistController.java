package com.north.dentalclinic.dentist;

import com.north.dentalclinic.shared.dto.AppointmentDto;
import com.north.dentalclinic.shared.dto.DentistDto;
import com.north.dentalclinic.shared.exception.UnAuthorizationException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/v1/dentists")
@RequiredArgsConstructor
@Tag(name = "Dentist", description = "Endpoints for dentist management")
public class DentistController {
    private final DentistService dentistService;

    @GetMapping("/clinic/{clinicId}")
    @Operation(summary = "Get all dentists by clinic")
    public ResponseEntity<List<DentistDto>> getAllByClinic(@PathVariable Long clinicId) {
        return ResponseEntity.ok(dentistService.getAllByClinic(clinicId));
    }

    @GetMapping("/profile")
    @Operation(summary = "Get dentist profile")
    @PreAuthorize("hasRole('DENTIST')")
    public ResponseEntity<DentistDto> getProfile() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            throw new UnAuthorizationException("Authentication is null");
        }
        return ResponseEntity.ok(dentistService.getProfile(authentication.getName()));
    }

    @PutMapping("/profile")
    @Operation(summary = "Update dentist profile")
    @PreAuthorize("hasRole('DENTIST')")
    public ResponseEntity<DentistDto> updateProfile(@RequestBody DentistDto dto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            throw new UnAuthorizationException("Authentication is null");
        }
        return ResponseEntity.ok(dentistService.updateProfile(authentication.getName(), dto));
    }

    @PostMapping("/profile")
    @Operation(summary = "Create dentist profile")
    @PreAuthorize("hasRole('DENTIST')")
    public ResponseEntity<DentistDto> createProfile(@RequestBody DentistDto dto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            throw new UnAuthorizationException("Authentication is null");
        }
        return ResponseEntity.ok(dentistService.createProfile(authentication.getName(), dto));
    }

    @GetMapping("/appointments")
    @Operation(summary = "Get all appointments for the logged-in dentist across all clinics")
    @PreAuthorize("hasRole('DENTIST')")
    public ResponseEntity<List<AppointmentDto>> getMyAppointments() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            throw new UnAuthorizationException("Authentication is null");
        }
        return ResponseEntity.ok(dentistService.getAppointmentsByDentist(authentication.getName()));
    }

    @GetMapping("/availability/{dentistId}")
    @Operation(summary = "Check dentist availability")
    public ResponseEntity<Boolean> checkAvailability(
            @PathVariable Long dentistId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return ResponseEntity.ok(dentistService.isAvailable(dentistId, start, end));
    }

    @GetMapping("/patient/{patientId}/history")
    @Operation(summary = "View patient's treatment history")
    @PreAuthorize("hasRole('DENTIST') or hasRole('CLINIC_ADMIN')")
    public ResponseEntity<List<AppointmentDto>> getPatientHistory(@PathVariable Long patientId) {
        return ResponseEntity.ok(dentistService.getPatientHistory(patientId));
    }
}
