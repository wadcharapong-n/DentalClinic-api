package com.north.dentalclinic.shared.mapper;

import com.north.dentalclinic.payment.Payment;
import com.north.dentalclinic.shared.dto.PaymentDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentMapper {
    PaymentDto toDto(Payment payment);
    Payment toEntity(PaymentDto paymentDto);
}
