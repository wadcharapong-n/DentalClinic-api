package com.north.dentalclinic.clinic;

import com.north.dentalclinic.shared.dto.BusinessHourDto;
import com.north.dentalclinic.shared.dto.ClinicDto;
import com.north.dentalclinic.shared.dto.DentalServiceDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/clinics")
@RequiredArgsConstructor
@Tag(name = "Clinic Management", description = "Endpoints for managing clinic profiles")
@SecurityRequirement(name = "bearerAuth")
public class ClinicController {
    private final ClinicService clinicService;

    // Clinic Profile
    @GetMapping
    @Operation(summary = "Get all clinics for the current tenant")
    public ResponseEntity<List<ClinicDto>> getAllClinics() {
        return ResponseEntity.ok(clinicService.getAllClinics());
    }

    @PostMapping
    @PreAuthorize("hasRole('CLINIC_ADMIN') or hasRole('SUPER_ADMIN')")
    @Operation(summary = "Create a new clinic profile")
    public ResponseEntity<ClinicDto> createClinic(@RequestBody ClinicDto clinicDto) {
        return ResponseEntity.ok(clinicService.createClinic(clinicDto));
    }

    @PutMapping
    @PreAuthorize("hasRole('CLINIC_ADMIN') or hasRole('SUPER_ADMIN')")
    @Operation(summary = "Create a new clinic profile")
    public ResponseEntity<ClinicDto> updateClinic(@RequestBody ClinicDto clinicDto) {
        return ResponseEntity.ok(clinicService.updateClinic(clinicDto));
    }

    // Services
    @GetMapping("/services")
    @Operation(summary = "Get all services")
    public ResponseEntity<List<DentalServiceDto>> getAllServices() {
        return ResponseEntity.ok(clinicService.getAllServices());
    }

    @PostMapping("/services")
    @PreAuthorize("hasRole('CLINIC_ADMIN')")
    @Operation(summary = "Create a new service")
    public ResponseEntity<DentalServiceDto> createService(@RequestBody DentalServiceDto dto) {
        return ResponseEntity.ok(clinicService.createService(dto));
    }

    @PutMapping("/services")
    @PreAuthorize("hasRole('CLINIC_ADMIN')")
    @Operation(summary = "Create a new service")
    public ResponseEntity<DentalServiceDto> updateService(@RequestBody DentalServiceDto dto) {
        return ResponseEntity.ok(clinicService.updateService(dto));
    }

    // Business Hours
    @GetMapping("/business-hours")
    @Operation(summary = "Get business hours")
    public ResponseEntity<List<BusinessHourDto>> getBusinessHours() {
        return ResponseEntity.ok(clinicService.getBusinessHours());
    }

    @PutMapping("/business-hours")
    @PreAuthorize("hasRole('CLINIC_ADMIN')")
    @Operation(summary = "Update business hour")
    public ResponseEntity<BusinessHourDto> updateBusinessHour(@RequestBody BusinessHourDto dto) {
        return ResponseEntity.ok(clinicService.updateBusinessHour(dto));
    }
}
