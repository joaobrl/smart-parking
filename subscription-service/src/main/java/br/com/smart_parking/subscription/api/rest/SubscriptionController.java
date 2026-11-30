package br.com.smart_parking.subscription.api.rest;

import br.com.smart_parking.subscription.core.port.in.dto.SubscriptionRequestDto;
import br.com.smart_parking.subscription.core.port.out.dto.SubscriptionResponseDto;
import br.com.smart_parking.subscription.core.port.out.dto.SubscriptionVerificationResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.UUID;

@RequestMapping("/smart-parking/assinaturas")
public interface SubscriptionController {

    @PostMapping
    ResponseEntity<SubscriptionResponseDto> createSubscription(@Valid @RequestBody SubscriptionRequestDto request, UriComponentsBuilder uri);

    @GetMapping
    ResponseEntity<List<SubscriptionResponseDto>> listSubscriptions(@RequestParam(name = "cliente_id", required = false) UUID customerId,
                                                                    @RequestParam(name = "status", required = false) String status);

    @GetMapping("/{id}")
    ResponseEntity<SubscriptionResponseDto> findSubscription(@PathVariable UUID id);

    @PatchMapping("/{id}/cancelamento")
    ResponseEntity<SubscriptionResponseDto> cancelSubscription(@PathVariable UUID id);

    @GetMapping("/verificacao")
    ResponseEntity<SubscriptionVerificationResponseDto> verifyLicensePlate(@RequestParam("placa") String licensePlate);
}
