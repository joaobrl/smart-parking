package br.com.smart_parking.payment.api.rest;

import br.com.smart_parking.payment.core.port.in.dto.PaymentConfirmationRequestDto;
import br.com.smart_parking.payment.core.port.out.dto.PaymentResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.UUID;

@RequestMapping("/smart-parking/pagamentos")
public interface PaymentController {

    @GetMapping
    ResponseEntity<List<PaymentResponseDto>> listPayments(@RequestParam(name = "status", required = false) String status,
                                                          @RequestParam(name = "tipo", required = false) String referenceType);

    @GetMapping("/{id}")
    ResponseEntity<PaymentResponseDto> findPayment(@PathVariable UUID id);

    @PostMapping("/{id}/confirmacao")
    ResponseEntity<PaymentResponseDto> confirmPayment(@PathVariable UUID id, @Valid @RequestBody PaymentConfirmationRequestDto request);

    @PatchMapping("/{id}/cancelamento")
    ResponseEntity<PaymentResponseDto> cancelPayment(@PathVariable UUID id);
}
