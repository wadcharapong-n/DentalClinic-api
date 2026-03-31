package com.north.dentalclinic.report;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/v1/reports")
@RequiredArgsConstructor
@Tag(name = "Reports", description = "Endpoints for business reports")
@SecurityRequirement(name = "bearerAuth")
public class ReportController {
    private final ReportService reportService;

    @GetMapping("/revenue")
    @PreAuthorize("hasRole('CLINIC_ADMIN')")
    @Operation(summary = "Get revenue report")
    public ResponseEntity<Map<String, Object>> getRevenue() {
        return ResponseEntity.ok(reportService.getRevenueReport());
    }

    @GetMapping("/patient-volume")
    @PreAuthorize("hasRole('CLINIC_ADMIN')")
    @Operation(summary = "Get patient volume report")
    public ResponseEntity<Map<String, Object>> getPatientVolume() {
        return ResponseEntity.ok(reportService.getPatientVolumeReport());
    }
}
