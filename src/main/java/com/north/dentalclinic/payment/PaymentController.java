package com.north.dentalclinic.payment;

import com.north.dentalclinic.shared.dto.PaymentDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/payments")
@RequiredArgsConstructor
@Tag(name = "Payment Management", description = "Endpoints for managing payments")
@SecurityRequirement(name = "bearerAuth")
public class PaymentController {
    private final PaymentService paymentService;

    @GetMapping
    @PreAuthorize("hasRole('CLINIC_ADMIN') or hasRole('STAFF')")
    @Operation(summary = "Get all payments")
    public ResponseEntity<List<PaymentDto>> getAll() {
        return ResponseEntity.ok(paymentService.getAllPayments());
    }

    @PostMapping
    @PreAuthorize("hasRole('CLINIC_ADMIN') or hasRole('STAFF') or hasRole('PATIENT')")
    @Operation(summary = "Process a payment")
    public ResponseEntity<PaymentDto> process(@RequestBody PaymentDto dto) {
        return ResponseEntity.ok(paymentService.processPayment(dto));
    }
}
