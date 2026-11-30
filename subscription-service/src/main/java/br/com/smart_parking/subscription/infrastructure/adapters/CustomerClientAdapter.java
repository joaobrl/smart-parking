package br.com.smart_parking.subscription.infrastructure.adapters;

import br.com.smart_parking.subscription.core.port.out.CustomerClientPortOut;
import br.com.smart_parking.subscription.infrastructure.client.RemoteErrorTranslator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

import java.util.UUID;

@Slf4j
@Component
public class CustomerClientAdapter implements CustomerClientPortOut {

    private static final String SERVICE = "clientes";

    private final RestClient restClient;
    private final RemoteErrorTranslator errorTranslator;

    public CustomerClientAdapter(@Qualifier("customerRestClient") RestClient restClient, RemoteErrorTranslator errorTranslator) {
        this.restClient = restClient;
        this.errorTranslator = errorTranslator;
    }

    @Override
    public boolean customerExists(UUID customerId) {
        try {
            return restClient.get()
                    .uri("/smart-parking/clientes/{id}", customerId)
                    .exchange((request, response) -> {
                        if (response.getStatusCode().isSameCodeAs(HttpStatus.NOT_FOUND)) {
                            return false;
                        }
                        if (response.getStatusCode().isError()) {
                            throw errorTranslator.translate(SERVICE, response);
                        }
                        return true;
                    });
        } catch (ResourceAccessException ex) {
            log.error("Serviço de clientes indisponível: {}", ex.getMessage());
            throw errorTranslator.unavailable(SERVICE);
        }
    }
}
