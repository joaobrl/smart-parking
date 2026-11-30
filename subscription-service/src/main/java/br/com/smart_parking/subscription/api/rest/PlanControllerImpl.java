package br.com.smart_parking.subscription.api.rest;

import br.com.smart_parking.subscription.core.port.in.PlanPortIn;
import br.com.smart_parking.subscription.core.port.in.dto.PlanRequestDto;
import br.com.smart_parking.subscription.core.port.out.dto.PlanResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class PlanControllerImpl implements PlanController {

    private final PlanPortIn planPortIn;

    @Override
    public ResponseEntity<PlanResponseDto> createPlan(PlanRequestDto request, UriComponentsBuilder uriBuilder) {
        var plan = planPortIn.createPlan(request);
        var uri = uriBuilder.path("/smart-parking/planos/{id}").buildAndExpand(plan.id()).toUri();
        return ResponseEntity.created(uri).body(plan);
    }

    @Override
    public ResponseEntity<List<PlanResponseDto>> listPlans() {
        return ResponseEntity.ok(planPortIn.listPlans());
    }

    @Override
    public ResponseEntity<PlanResponseDto> findPlan(UUID id) {
        return ResponseEntity.ok(planPortIn.findPlan(id));
    }

    @Override
    public ResponseEntity<PlanResponseDto> deactivatePlan(UUID id) {
        return ResponseEntity.ok(planPortIn.deactivatePlan(id));
    }
}
