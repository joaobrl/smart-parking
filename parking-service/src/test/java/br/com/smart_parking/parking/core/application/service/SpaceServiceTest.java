package br.com.smart_parking.parking.core.application.service;

import br.com.smart_parking.parking.core.domain.Address;
import br.com.smart_parking.parking.core.domain.Parking;
import br.com.smart_parking.parking.core.domain.QuotaPolicy;
import br.com.smart_parking.parking.core.domain.Space;
import br.com.smart_parking.parking.core.domain.enums.PreferentialType;
import br.com.smart_parking.parking.core.domain.enums.SpaceStatus;
import br.com.smart_parking.parking.core.domain.enums.VehicleCategory;
import br.com.smart_parking.parking.core.domain.exception.BusinessException;
import br.com.smart_parking.parking.core.domain.exception.NotFoundException;
import br.com.smart_parking.parking.core.mapper.SpaceWebMapper;
import br.com.smart_parking.parking.core.port.in.dto.SpaceAllocationRequestDto;
import br.com.smart_parking.parking.core.port.in.dto.SpaceRequestDto;
import br.com.smart_parking.parking.core.port.out.ParkingPortOut;
import br.com.smart_parking.parking.core.port.out.SpacePortOut;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.never;

@ExtendWith(MockitoExtension.class)
class SpaceServiceTest {

    @Mock
    private ParkingPortOut parkingPortOut;

    @Mock
    private SpacePortOut spacePortOut;

    @Mock
    private SpaceWebMapper mapper;

    @InjectMocks
    private SpaceService service;

    private Parking parking;

    @BeforeEach
    void setUp() {
        parking = new Parking("Centro", new Address("Rua A", "1", "Centro", "São Paulo", "SP", "01000-000"),
                new QuotaPolicy(5, 2, 0, 20));
    }

    @Test
    void shouldRejectDuplicatedCodeInsideBatch() {
        given(parkingPortOut.findById(parking.getId())).willReturn(Optional.of(parking));
        given(spacePortOut.findByParkingId(parking.getId())).willReturn(List.of());
        var request = List.of(
                new SpaceRequestDto("A1", VehicleCategory.CAR, false, null),
                new SpaceRequestDto("A1", VehicleCategory.CAR, false, null));

        var exception = assertThrows(BusinessException.class, () -> service.createSpaces(parking.getId(), request));

        assertEquals("Código de vaga duplicado: A1", exception.getMessage());
        then(spacePortOut).should(never()).saveAll(anyList());
    }

    @Test
    void shouldRejectCreationWhenParkingDoesNotExist() {
        UUID id = UUID.randomUUID();
        given(parkingPortOut.findById(id)).willReturn(Optional.empty());

        assertThrows(NotFoundException.class,
                () -> service.createSpaces(id, List.of(new SpaceRequestDto("A1", VehicleCategory.CAR, false, null))));
    }

    @Test
    void shouldBlockPayPerUseVehicleWhenOnlyReservedSpacesRemain() {
        given(parkingPortOut.findById(parking.getId())).willReturn(Optional.of(parking));
        given(spacePortOut.countActive(parking.getId(), VehicleCategory.CAR)).willReturn(10L);
        given(spacePortOut.countAvailable(parking.getId(), VehicleCategory.CAR)).willReturn(2L);
        var request = new SpaceAllocationRequestDto(parking.getId(), VehicleCategory.CAR, false, null, false);

        var exception = assertThrows(BusinessException.class, () -> service.allocateSpace(request));

        assertEquals("As vagas disponíveis para a categoria CARRO estão reservadas para assinantes.", exception.getMessage());
        then(spacePortOut).should(never()).occupyFirstAvailable(any(), any(), any(Boolean.class), any());
    }

    @Test
    void shouldAllocateSubscriberEvenWhenOnlyReservedSpacesRemain() {
        var space = new Space(UUID.randomUUID(), "A1", parking.getId(), VehicleCategory.CAR, false,
                PreferentialType.NONE, SpaceStatus.OCCUPIED, null, null);
        given(parkingPortOut.findById(parking.getId())).willReturn(Optional.of(parking));
        given(spacePortOut.occupyFirstAvailable(parking.getId(), VehicleCategory.CAR, false, PreferentialType.NONE))
                .willReturn(Optional.of(space));
        var request = new SpaceAllocationRequestDto(parking.getId(), VehicleCategory.CAR, false, null, true);

        service.allocateSpace(request);

        then(spacePortOut).should(never()).countAvailable(any(), any());
        then(mapper).should().toResponse(space);
    }

    @Test
    void shouldFallBackToRegularSpaceWhenChargingSpacesAreFull() {
        var space = new Space(UUID.randomUUID(), "B1", parking.getId(), VehicleCategory.CAR, false,
                PreferentialType.NONE, SpaceStatus.OCCUPIED, null, null);
        given(parkingPortOut.findById(parking.getId())).willReturn(Optional.of(parking));
        given(spacePortOut.occupyFirstAvailable(parking.getId(), VehicleCategory.CAR, true, PreferentialType.NONE))
                .willReturn(Optional.empty());
        given(spacePortOut.occupyFirstAvailable(parking.getId(), VehicleCategory.CAR, false, PreferentialType.NONE))
                .willReturn(Optional.of(space));
        var request = new SpaceAllocationRequestDto(parking.getId(), VehicleCategory.CAR, true, null, true);

        service.allocateSpace(request);

        then(mapper).should().toResponse(space);
    }

    @Test
    void shouldFailWhenNoCompatibleSpaceIsAvailable() {
        given(parkingPortOut.findById(parking.getId())).willReturn(Optional.of(parking));
        given(spacePortOut.occupyFirstAvailable(parking.getId(), VehicleCategory.TRUCK, false, PreferentialType.NONE))
                .willReturn(Optional.empty());
        var request = new SpaceAllocationRequestDto(parking.getId(), VehicleCategory.TRUCK, false, null, true);

        var exception = assertThrows(BusinessException.class, () -> service.allocateSpace(request));

        assertEquals("Não há vagas disponíveis para a categoria CAMINHAO neste estacionamento.", exception.getMessage());
    }

    @Test
    void shouldRejectReleaseOfSpaceThatIsNotOccupied() {
        var space = new Space("A1", parking.getId(), VehicleCategory.CAR, false, null);
        given(spacePortOut.findById(space.getId())).willReturn(Optional.of(space));

        assertThrows(BusinessException.class, () -> service.releaseSpace(space.getId()));
        then(spacePortOut).should(never()).save(any());
    }
}
