package br.com.smart_parking.subscription.infrastructure.client;

import br.com.smart_parking.subscription.core.domain.exception.IntegrationException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;

/**
 * Converts an error response from another service into an IntegrationException,
 * keeping the original status and the Portuguese message sent by that service.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class RemoteErrorTranslator {

    private final JsonMapper jsonMapper;

    public IntegrationException translate(String serviceName, ClientHttpResponse response) throws IOException {
        int status = response.getStatusCode().value();
        String message = "Erro ao comunicar com o serviço de " + serviceName + ".";
        try {
            JsonNode body = jsonMapper.readTree(response.getBody());
            if (body != null && body.hasNonNull("mensagem")) {
                message = body.get("mensagem").asString();
            }
        } catch (RuntimeException ex) {
            log.warn("Resposta de erro do serviço de {} não pôde ser lida: {}", serviceName, ex.getMessage());
        }
        return new IntegrationException(status >= 500 ? 502 : status, message);
    }

    public IntegrationException unavailable(String serviceName) {
        return new IntegrationException(503, "Serviço de " + serviceName + " indisponível no momento. Tente novamente.");
    }
}
