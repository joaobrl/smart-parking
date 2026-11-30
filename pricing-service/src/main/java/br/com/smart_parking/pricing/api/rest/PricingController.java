package br.com.smart_parking.pricing.api.rest;

import br.com.smart_parking.pricing.core.port.in.dto.PriceCalculationRequestDto;
import br.com.smart_parking.pricing.core.port.in.dto.PriceTableRequestDto;
import br.com.smart_parking.pricing.core.port.out.dto.PriceCalculationResponseDto;
import br.com.smart_parking.pricing.core.port.out.dto.PriceTableResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RequestMapping("/smart-parking/tarifas")
public interface PricingController {

    @GetMapping
    ResponseEntity<List<PriceTableResponseDto>> listPriceTables();

    @PutMapping("/{categoria}")
    ResponseEntity<PriceTableResponseDto> updatePriceTable(@PathVariable("categoria") String category,
                                                           @RequestParam(name = "eletrico", defaultValue = "false") boolean electric,
                                                           @Valid @RequestBody PriceTableRequestDto request);

    @PostMapping("/calculo")
    ResponseEntity<PriceCalculationResponseDto> calculate(@Valid @RequestBody PriceCalculationRequestDto request);
}
