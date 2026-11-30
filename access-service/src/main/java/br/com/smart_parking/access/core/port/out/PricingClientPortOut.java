package br.com.smart_parking.access.core.port.out;

import br.com.smart_parking.access.core.domain.PriceQuote;
import br.com.smart_parking.access.core.domain.enums.VehicleCategory;

import java.time.LocalDateTime;

public interface PricingClientPortOut {

    PriceQuote calculate(VehicleCategory category, boolean electric, LocalDateTime entryTime, LocalDateTime exitTime);
}
