package br.com.smart_parking.pricing.api.rest;

import br.com.smart_parking.pricing.core.domain.enums.VehicleCategory;
import br.com.smart_parking.pricing.core.port.in.PricingPortIn;
import br.com.smart_parking.pricing.core.port.in.dto.PriceCalculationRequestDto;
import br.com.smart_parking.pricing.core.port.in.dto.PriceTableRequestDto;
import br.com.smart_parking.pricing.core.port.out.dto.PriceCalculationResponseDto;
import br.com.smart_parking.pricing.core.port.out.dto.PriceTableResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class PricingControllerImpl implements PricingController {

    private final PricingPortIn pricingPortIn;

    @Override
    public ResponseEntity<List<PriceTableResponseDto>> listPriceTables() {
        return ResponseEntity.ok(pricingPortIn.listPriceTables());
    }

    @Override
    public ResponseEntity<PriceTableResponseDto> updatePriceTable(String category, boolean electric, PriceTableRequestDto request) {
        return ResponseEntity.ok(pricingPortIn.updatePriceTable(VehicleCategory.fromLabel(category), electric, request));
    }

    @Override
    public ResponseEntity<PriceCalculationResponseDto> calculate(PriceCalculationRequestDto request) {
        return ResponseEntity.ok(pricingPortIn.calculate(request));
    }
}
