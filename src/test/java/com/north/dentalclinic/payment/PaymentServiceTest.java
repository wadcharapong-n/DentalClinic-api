package com.north.dentalclinic.payment;

import com.north.dentalclinic.shared.dto.PaymentDto;
import com.north.dentalclinic.shared.mapper.PaymentMapper;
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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;
    @Mock
    private PaymentMapper paymentMapper;

    @InjectMocks
    private PaymentService paymentService;

    @BeforeEach
    void setUp() {
        TenantContext.setCurrentTenant("tenant1");
    }

    @AfterEach
    void tearDown() {
        TenantContext.clear();
    }

    @Test
    void getAllPayments_ShouldReturnList() {
        Payment payment = new Payment();
        PaymentDto dto = PaymentDto.builder().amount(BigDecimal.TEN).build();
        when(paymentRepository.findAllByTenantId("tenant1")).thenReturn(List.of(payment));
        when(paymentMapper.toDto(any())).thenReturn(dto);

        List<PaymentDto> result = paymentService.getAllPayments();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(BigDecimal.TEN, result.get(0).getAmount());
    }

    @Test
    void processPayment_ShouldReturnPaidPayment() {
        Payment payment = new Payment();
        PaymentDto dto = PaymentDto.builder().amount(BigDecimal.TEN).build();
        when(paymentMapper.toEntity(any())).thenReturn(payment);
        when(paymentRepository.save(any())).thenReturn(payment);
        when(paymentMapper.toDto(any())).thenReturn(dto);

        PaymentDto result = paymentService.processPayment(dto);

        assertNotNull(result);
        assertEquals(BigDecimal.TEN, result.getAmount());
    }
}
