package br.com.smart_parking.payment.core.mapper;

import br.com.smart_parking.payment.core.domain.Payment;
import br.com.smart_parking.payment.core.port.out.dto.PaymentResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentWebMapper {

    PaymentResponseDto toResponse(Payment payment);
}
