package com.north.dentalclinic.report;

import com.north.dentalclinic.appointment.Appointment;
import com.north.dentalclinic.appointment.AppointmentRepository;
import com.north.dentalclinic.payment.Payment;
import com.north.dentalclinic.payment.PaymentRepository;
import com.north.dentalclinic.shared.multitenancy.TenantContext;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReportServiceTest {

    @Mock
    private PaymentRepository paymentRepository;
    @Mock
    private AppointmentRepository appointmentRepository;

    @InjectMocks
    private ReportService reportService;

    @BeforeEach
    void setUp() {
        TenantContext.setCurrentTenant("tenant1");
    }

    @AfterEach
    void tearDown() {
        TenantContext.clear();
    }

    @Test
    void getRevenueReport_ShouldReturnTotal() {
        Payment p1 = Payment.builder().amount(new BigDecimal("100")).build();
        Payment p2 = Payment.builder().amount(new BigDecimal("200")).build();
        when(paymentRepository.findAllByTenantId("tenant1")).thenReturn(List.of(p1, p2));

        Map<String, Object> result = reportService.getRevenueReport();

        assertNotNull(result);
        assertEquals(new BigDecimal("300"), result.get("totalRevenue"));
    }

    @Test
    void getPatientVolumeReport_ShouldReturnCount() {
        Appointment a1 = new Appointment();
        when(appointmentRepository.findAllByTenantId("tenant1")).thenReturn(List.of(a1));

        Map<String, Object> result = reportService.getPatientVolumeReport();

        assertNotNull(result);
        assertEquals(1L, result.get("patientVolume"));
    }
}
