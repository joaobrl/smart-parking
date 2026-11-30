package br.com.smart_parking.pricing.infrastructure.config;

import br.com.smart_parking.pricing.core.domain.PriceTable;
import br.com.smart_parking.pricing.core.domain.enums.VehicleCategory;
import br.com.smart_parking.pricing.core.port.out.PriceTablePortOut;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.List;

/**
 * Seeds the initial price tables. Values are placeholders until the business defines the real ones.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class PriceTableSeeder implements ApplicationRunner {

    private static final int FRACTION_MINUTES = 15;
    private static final int TOLERANCE_MINUTES = 15;
    private static final LocalTime OVERNIGHT_START = LocalTime.of(22, 0);
    private static final LocalTime OVERNIGHT_END = LocalTime.of(6, 0);

    private final PriceTablePortOut priceTablePortOut;

    @Override
    public void run(ApplicationArguments args) {
        if (!priceTablePortOut.isEmpty()) {
            return;
        }
        List.of(
                table(VehicleCategory.CAR, false, "4.00", "60.00", "35.00"),
                table(VehicleCategory.CAR, true, "5.00", "75.00", "45.00"),
                table(VehicleCategory.MOTORCYCLE, false, "2.00", "30.00", "18.00"),
                table(VehicleCategory.MOTORCYCLE, true, "2.50", "37.50", "22.00"),
                table(VehicleCategory.TRUCK, false, "8.00", "120.00", "70.00"),
                table(VehicleCategory.TRUCK, true, "10.00", "150.00", "90.00")
        ).forEach(priceTablePortOut::save);
        log.info("Tabelas de preço iniciais cadastradas com valores provisórios.");
    }

    private PriceTable table(VehicleCategory category, boolean electric, String fraction, String dailyCap, String overnight) {
        return new PriceTable(category, electric, new BigDecimal(fraction), FRACTION_MINUTES, TOLERANCE_MINUTES,
                new BigDecimal(dailyCap), new BigDecimal(overnight), OVERNIGHT_START, OVERNIGHT_END);
    }
}
