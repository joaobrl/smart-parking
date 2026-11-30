package br.com.smart_parking.subscription.core.application.service;

import br.com.smart_parking.subscription.core.domain.Plan;
import br.com.smart_parking.subscription.core.domain.exception.BusinessException;
import br.com.smart_parking.subscription.core.domain.exception.NotFoundException;
import br.com.smart_parking.subscription.core.mapper.SubscriptionWebMapper;
import br.com.smart_parking.subscription.core.port.in.PlanPortIn;
import br.com.smart_parking.subscription.core.port.in.dto.PlanRequestDto;
import br.com.smart_parking.subscription.core.port.out.PlanPortOut;
import br.com.smart_parking.subscription.core.port.out.dto.PlanResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class PlanService implements PlanPortIn {

    private final PlanPortOut planPortOut;
    private final SubscriptionWebMapper mapper;

    @Override
    public PlanResponseDto createPlan(PlanRequestDto request) {
        if (planPortOut.existsByName(request.name())) {
            throw new BusinessException("Já existe um plano com o nome '" + request.name() + "'.");
        }
        var plan = new Plan(request.name(), request.category(), request.electric(), request.monthlyPrice());
        planPortOut.save(plan);
        log.info("Plano cadastrado: id={}, nome={}, categoria={}, eletrico={}",
                plan.getId(), plan.getName(), plan.getCategory().getLabel(), plan.isElectric());
        return mapper.toResponse(plan);
    }

    @Override
    public List<PlanResponseDto> listPlans() {
        return planPortOut.findAll().stream().map(mapper::toResponse).toList();
    }

    @Override
    public PlanResponseDto findPlan(UUID id) {
        return mapper.toResponse(getPlan(id));
    }

    @Override
    public PlanResponseDto deactivatePlan(UUID id) {
        var plan = getPlan(id);
        plan.deactivate();
        planPortOut.save(plan);
        log.info("Plano desativado: id={}", id);
        return mapper.toResponse(plan);
    }

    private Plan getPlan(UUID id) {
        return planPortOut.findById(id)
                .orElseThrow(() -> new NotFoundException("Plano com id " + id + " não encontrado."));
    }
}
