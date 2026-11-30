package br.com.smart_parking.access.infrastructure.adapters;

import br.com.smart_parking.access.core.domain.AllocatedSpace;
import br.com.smart_parking.access.core.domain.enums.PreferentialType;
import br.com.smart_parking.access.core.domain.enums.VehicleCategory;
import br.com.smart_parking.access.core.port.out.ParkingClientPortOut;
import br.com.smart_parking.access.infrastructure.client.RemoteErrorTranslator;
import br.com.smart_parking.access.infrastructure.client.dto.SpaceAllocationRequest;
import br.com.smart_parking.access.infrastructure.client.dto.SpaceResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

import java.util.UUID;

@Slf4j
@Component
public class ParkingClientAdapter implements ParkingClientPortOut {

    private static final String SERVICE = "estacionamento";

    private final RestClient restClient;
    private final RemoteErrorTranslator errorTranslator;

    public ParkingClientAdapter(@Qualifier("parkingRestClient") RestClient restClient, RemoteErrorTranslator errorTranslator) {
        this.restClient = restClient;
        this.errorTranslator = errorTranslator;
    }

    @Override
    public AllocatedSpace allocateSpace(UUID parkingId, VehicleCategory category, boolean electric,
                                        PreferentialType preferentialType, boolean subscriber) {
        try {
            SpaceResponse response = restClient.post()
                    .uri("/smart-parking/vagas/alocacao")
                    .body(new SpaceAllocationRequest(parkingId, category, electric, preferentialType, subscriber))
                    .retrieve()
                    .onStatus(HttpStatusCode::isError, (request, res) -> {
                        throw errorTranslator.translate(SERVICE, res);
                    })
                    .body(SpaceResponse.class);
            return new AllocatedSpace(response.id(), response.code(), response.electric());
        } catch (ResourceAccessException ex) {
            log.error("Serviço de estacionamento indisponível ao alocar vaga: {}", ex.getMessage());
            throw errorTranslator.unavailable(SERVICE);
        }
    }

    @Override
    public void releaseSpace(UUID spaceId) {
        try {
            restClient.patch()
                    .uri("/smart-parking/vagas/{id}/liberacao", spaceId)
                    .retrieve()
                    .onStatus(HttpStatusCode::isError, (request, res) -> {
                        throw errorTranslator.translate(SERVICE, res);
                    })
                    .toBodilessEntity();
        } catch (RuntimeException ex) {
            log.error("Não foi possível liberar a vaga {}: {}", spaceId, ex.getMessage());
        }
    }
}
