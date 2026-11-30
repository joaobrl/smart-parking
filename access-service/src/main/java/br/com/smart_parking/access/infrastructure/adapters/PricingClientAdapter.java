package br.com.smart_parking.access.infrastructure.adapters;

import br.com.smart_parking.access.core.domain.PriceQuote;
import br.com.smart_parking.access.core.domain.enums.VehicleCategory;
import br.com.smart_parking.access.core.port.out.PricingClientPortOut;
import br.com.smart_parking.access.infrastructure.client.RemoteErrorTranslator;
import br.com.smart_parking.access.infrastructure.client.dto.PriceCalculationRequest;
import br.com.smart_parking.access.infrastructure.client.dto.PriceCalculationResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

import java.time.LocalDateTime;

@Slf4j
@Component
public class PricingClientAdapter implements PricingClientPortOut {

    private static final String SERVICE = "tarifas";

    private final RestClient restClient;
    private final RemoteErrorTranslator errorTranslator;

    public PricingClientAdapter(@Qualifier("pricingRestClient") RestClient restClient, RemoteErrorTranslator errorTranslator) {
        this.restClient = restClient;
        this.errorTranslator = errorTranslator;
    }

    @Override
    public PriceQuote calculate(VehicleCategory category, boolean electric, LocalDateTime entryTime, LocalDateTime exitTime) {
        try {
            PriceCalculationResponse response = restClient.post()
                    .uri("/smart-parking/tarifas/calculo")
                    .body(new PriceCalculationRequest(category, electric, entryTime, exitTime))
                    .retrieve()
                    .onStatus(HttpStatusCode::isError, (request, res) -> {
                        throw errorTranslator.translate(SERVICE, res);
                    })
                    .body(PriceCalculationResponse.class);
            return new PriceQuote(response.amount(), response.rule());
        } catch (ResourceAccessException ex) {
            log.error("Serviço de tarifas indisponível: {}", ex.getMessage());
            throw errorTranslator.unavailable(SERVICE);
        }
    }
}
