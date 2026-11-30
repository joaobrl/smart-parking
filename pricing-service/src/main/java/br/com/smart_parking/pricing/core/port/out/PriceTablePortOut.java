package br.com.smart_parking.pricing.core.port.out;

import br.com.smart_parking.pricing.core.domain.PriceTable;
import br.com.smart_parking.pricing.core.domain.enums.VehicleCategory;

import java.util.List;
import java.util.Optional;

public interface PriceTablePortOut {

    Optional<PriceTable> findByCategoryAndElectric(VehicleCategory category, boolean electric);

    List<PriceTable> findAll();

    void save(PriceTable priceTable);

    boolean isEmpty();
}
