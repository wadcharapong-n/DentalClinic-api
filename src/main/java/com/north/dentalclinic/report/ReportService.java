package com.north.dentalclinic.report;

import com.north.dentalclinic.appointment.AppointmentRepository;
import com.north.dentalclinic.payment.Payment;
import com.north.dentalclinic.payment.PaymentRepository;
import com.north.dentalclinic.shared.multitenancy.TenantContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ReportService {
    private final PaymentRepository paymentRepository;
    private final AppointmentRepository appointmentRepository;

    public Map<String, Object> getRevenueReport() {
        String tenantId = TenantContext.getCurrentTenant();
        BigDecimal totalRevenue = paymentRepository.findAllByTenantId(tenantId)
                .stream()
                .map(Payment::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, Object> report = new HashMap<>();
        report.put("totalRevenue", totalRevenue);
        return report;
    }

    public Map<String, Object> getPatientVolumeReport() {
        String tenantId = TenantContext.getCurrentTenant();
        long count = appointmentRepository.findAllByTenantId(tenantId).size();
        
        Map<String, Object> report = new HashMap<>();
        report.put("patientVolume", count);
        return report;
    }
}
