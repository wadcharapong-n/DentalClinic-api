package com.north.dentalclinic.payment;

import com.north.dentalclinic.shared.dto.PaymentDto;
import com.north.dentalclinic.shared.mapper.PaymentMapper;
import com.north.dentalclinic.shared.multitenancy.TenantContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final PaymentMapper paymentMapper;

    public List<PaymentDto> getAllPayments() {
        return paymentRepository.findAllByTenantId(TenantContext.getCurrentTenant())
                .stream()
                .map(paymentMapper::toDto)
                .toList();
    }

    @Transactional
    public PaymentDto processPayment(PaymentDto dto) {
        Payment payment = paymentMapper.toEntity(dto);
        payment.setStatus(PaymentStatus.PAID);
        payment.setPaymentTime(LocalDateTime.now());
        return paymentMapper.toDto(paymentRepository.save(payment));
    }
}
