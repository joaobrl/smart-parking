package br.com.smart_parking.payment.api.rest;

import br.com.smart_parking.payment.core.domain.enums.PaymentReferenceType;
import br.com.smart_parking.payment.core.domain.enums.PaymentStatus;
import br.com.smart_parking.payment.core.port.in.PaymentPortIn;
import br.com.smart_parking.payment.core.port.in.dto.PaymentConfirmationRequestDto;
import br.com.smart_parking.payment.core.port.out.dto.PaymentResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class PaymentControllerImpl implements PaymentController {

    private final PaymentPortIn paymentPortIn;

    @Override
    public ResponseEntity<List<PaymentResponseDto>> listPayments(String status, String referenceType) {
        return ResponseEntity.ok(paymentPortIn.listPayments(
                status == null ? null : PaymentStatus.fromLabel(status),
                referenceType == null ? null : PaymentReferenceType.fromLabel(referenceType)));
    }

    @Override
    public ResponseEntity<PaymentResponseDto> findPayment(UUID id) {
        return ResponseEntity.ok(paymentPortIn.findPayment(id));
    }

    @Override
    public ResponseEntity<PaymentResponseDto> confirmPayment(UUID id, PaymentConfirmationRequestDto request) {
        return ResponseEntity.ok(paymentPortIn.confirmPayment(id, request.method()));
    }

    @Override
    public ResponseEntity<PaymentResponseDto> cancelPayment(UUID id) {
        return ResponseEntity.ok(paymentPortIn.cancelPayment(id));
    }
}
