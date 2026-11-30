package br.com.smart_parking.subscription.core.port.in;

import br.com.smart_parking.subscription.core.port.in.dto.PlanRequestDto;
import br.com.smart_parking.subscription.core.port.out.dto.PlanResponseDto;

import java.util.List;
import java.util.UUID;

public interface PlanPortIn {

    PlanResponseDto createPlan(PlanRequestDto request);

    List<PlanResponseDto> listPlans();

    PlanResponseDto findPlan(UUID id);

    PlanResponseDto deactivatePlan(UUID id);
}
