package com.north.dentalclinic.appointment;

import com.north.dentalclinic.shared.dto.AppointmentDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/appointments")
@RequiredArgsConstructor
@Tag(name = "Appointment Management", description = "Endpoints for managing appointments")
@SecurityRequirement(name = "bearerAuth")
public class AppointmentController {
    private final AppointmentService appointmentService;

    @GetMapping
    @PreAuthorize("hasRole('CLINIC_ADMIN') or hasRole('DENTIST') or hasRole('STAFF')")
    @Operation(summary = "Get all appointments")
    public ResponseEntity<List<AppointmentDto>> getAll() {
        return ResponseEntity.ok(appointmentService.getAllAppointments());
    }

    @PostMapping
    @PreAuthorize("hasRole('PATIENT') or hasRole('STAFF') or hasRole('DENTIST')")
    @Operation(summary = "Create an appointment")
    public ResponseEntity<AppointmentDto> create(@RequestBody AppointmentDto dto) {
        return ResponseEntity.ok(appointmentService.createAppointment(dto));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('CLINIC_ADMIN') or hasRole('STAFF') or hasRole('DENTIST')")
    @Operation(summary = "Update appointment status")
    public ResponseEntity<AppointmentDto> updateStatus(@PathVariable Long id, @RequestParam AppointmentStatus status) {
        return ResponseEntity.ok(appointmentService.updateStatus(id, status));
    }
}
