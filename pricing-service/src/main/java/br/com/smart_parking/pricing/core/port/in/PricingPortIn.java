package br.com.smart_parking.pricing.core.port.in;

import br.com.smart_parking.pricing.core.domain.enums.VehicleCategory;
import br.com.smart_parking.pricing.core.port.in.dto.PriceCalculationRequestDto;
import br.com.smart_parking.pricing.core.port.in.dto.PriceTableRequestDto;
import br.com.smart_parking.pricing.core.port.out.dto.PriceCalculationResponseDto;
import br.com.smart_parking.pricing.core.port.out.dto.PriceTableResponseDto;

import java.util.List;

public interface PricingPortIn {

    List<PriceTableResponseDto> listPriceTables();

    PriceTableResponseDto updatePriceTable(VehicleCategory category, boolean electric, PriceTableRequestDto request);

    PriceCalculationResponseDto calculate(PriceCalculationRequestDto request);
}
