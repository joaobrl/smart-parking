package br.com.smart_parking.subscription.api.rest;

import br.com.smart_parking.subscription.core.port.in.dto.PlanRequestDto;
import br.com.smart_parking.subscription.core.port.out.dto.PlanResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.UUID;

@RequestMapping("/smart-parking/planos")
public interface PlanController {

    @PostMapping
    ResponseEntity<PlanResponseDto> createPlan(@Valid @RequestBody PlanRequestDto request, UriComponentsBuilder uri);

    @GetMapping
    ResponseEntity<List<PlanResponseDto>> listPlans();

    @GetMapping("/{id}")
    ResponseEntity<PlanResponseDto> findPlan(@PathVariable UUID id);

    @PatchMapping("/{id}/desativacao")
    ResponseEntity<PlanResponseDto> deactivatePlan(@PathVariable UUID id);
}
