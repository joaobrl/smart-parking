package br.com.smart_parking.access.infrastructure.adapters;

import br.com.smart_parking.access.core.domain.SubscriptionInfo;
import br.com.smart_parking.access.core.port.out.SubscriptionClientPortOut;
import br.com.smart_parking.access.infrastructure.client.RemoteErrorTranslator;
import br.com.smart_parking.access.infrastructure.client.dto.SubscriptionVerificationResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

import java.util.Optional;

@Slf4j
@Component
public class SubscriptionClientAdapter implements SubscriptionClientPortOut {

    private static final String SERVICE = "assinaturas";

    private final RestClient restClient;
    private final RemoteErrorTranslator errorTranslator;

    public SubscriptionClientAdapter(@Qualifier("subscriptionRestClient") RestClient restClient, RemoteErrorTranslator errorTranslator) {
        this.restClient = restClient;
        this.errorTranslator = errorTranslator;
    }

    @Override
    public Optional<SubscriptionInfo> findActiveSubscription(String licensePlate) {
        try {
            return restClient.get()
                    .uri(uri -> uri.path("/smart-parking/assinaturas/verificacao").queryParam("placa", licensePlate).build())
                    .exchange((request, response) -> {
                        if (response.getStatusCode().isSameCodeAs(HttpStatus.NOT_FOUND)) {
                            return Optional.<SubscriptionInfo>empty();
                        }
                        if (response.getStatusCode().isError()) {
                            throw errorTranslator.translate(SERVICE, response);
                        }
                        SubscriptionVerificationResponse body = response.bodyTo(SubscriptionVerificationResponse.class);
                        return Optional.ofNullable(body).map(dto -> new SubscriptionInfo(
                                dto.subscriptionId(), dto.category(), dto.electric(), dto.licensePlates()));
                    });
        } catch (ResourceAccessException ex) {
            log.error("Serviço de assinaturas indisponível: {}", ex.getMessage());
            throw errorTranslator.unavailable(SERVICE);
        }
    }
}
