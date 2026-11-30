package br.com.smart_parking.pricing.core.mapper;

import br.com.smart_parking.pricing.core.domain.PriceCalculation;
import br.com.smart_parking.pricing.core.domain.PriceTable;
import br.com.smart_parking.pricing.core.port.out.dto.PriceCalculationResponseDto;
import br.com.smart_parking.pricing.core.port.out.dto.PriceTableResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PricingWebMapper {

    PriceTableResponseDto toResponse(PriceTable priceTable);

    PriceCalculationResponseDto toResponse(PriceCalculation calculation);
}
