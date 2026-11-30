package br.com.smart_parking.pricing.core.application.service;

import br.com.smart_parking.pricing.core.application.pricing.TicketPricingService;
import br.com.smart_parking.pricing.core.domain.PriceTable;
import br.com.smart_parking.pricing.core.domain.PricingContext;
import br.com.smart_parking.pricing.core.domain.enums.VehicleCategory;
import br.com.smart_parking.pricing.core.domain.exception.NotFoundException;
import br.com.smart_parking.pricing.core.mapper.PricingWebMapper;
import br.com.smart_parking.pricing.core.port.in.PricingPortIn;
import br.com.smart_parking.pricing.core.port.in.dto.PriceCalculationRequestDto;
import br.com.smart_parking.pricing.core.port.in.dto.PriceTableRequestDto;
import br.com.smart_parking.pricing.core.port.out.PriceTablePortOut;
import br.com.smart_parking.pricing.core.port.out.dto.PriceCalculationResponseDto;
import br.com.smart_parking.pricing.core.port.out.dto.PriceTableResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class PricingService implements PricingPortIn {

    private final PriceTablePortOut priceTablePortOut;
    private final TicketPricingService ticketPricingService;
    private final PricingWebMapper mapper;

    @Override
    public List<PriceTableResponseDto> listPriceTables() {
        return priceTablePortOut.findAll().stream().map(mapper::toResponse).toList();
    }

    @Override
    public PriceTableResponseDto updatePriceTable(VehicleCategory category, boolean electric, PriceTableRequestDto request) {
        PriceTable table = getTable(category, electric);
        table.update(request.fractionPrice(), request.fractionMinutes(), request.toleranceMinutes(), request.dailyCap(),
                request.overnightPrice(), request.overnightStart(), request.overnightEnd());
        priceTablePortOut.save(table);
        log.info("Tabela de preço atualizada: categoria={}, eletrico={}", category.getLabel(), electric);
        return mapper.toResponse(table);
    }

    @Override
    public PriceCalculationResponseDto calculate(PriceCalculationRequestDto request) {
        var context = new PricingContext(request.category(), request.electric(), request.entryTime(), request.exitTime());
        var calculation = ticketPricingService.calculatePrice(context, getTable(request.category(), request.electric()));
        log.info("Tarifa calculada: categoria={}, eletrico={}, minutos={}, regra={}, valor={}",
                request.category().getLabel(), request.electric(), calculation.durationInMinutes(),
                calculation.strategy(), calculation.amount());
        return mapper.toResponse(calculation);
    }

    private PriceTable getTable(VehicleCategory category, boolean electric) {
        return priceTablePortOut.findByCategoryAndElectric(category, electric)
                .orElseThrow(() -> new NotFoundException("Tabela de preço não encontrada para a categoria "
                        + category.getLabel() + (electric ? " elétrica." : ".")));
    }
}
