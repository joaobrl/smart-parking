package br.com.smart_parking.parking.core.application.service;

import br.com.smart_parking.parking.core.domain.Parking;
import br.com.smart_parking.parking.core.domain.QuotaCompliance;
import br.com.smart_parking.parking.core.domain.Space;
import br.com.smart_parking.parking.core.domain.SpaceAllocation;
import br.com.smart_parking.parking.core.domain.SpaceFilter;
import br.com.smart_parking.parking.core.domain.exception.BusinessException;
import br.com.smart_parking.parking.core.domain.exception.NotFoundException;
import br.com.smart_parking.parking.core.mapper.SpaceWebMapper;
import br.com.smart_parking.parking.core.port.in.SpacePortIn;
import br.com.smart_parking.parking.core.port.in.dto.SpaceAllocationRequestDto;
import br.com.smart_parking.parking.core.port.in.dto.SpaceRequestDto;
import br.com.smart_parking.parking.core.port.in.dto.SpaceUpdateRequestDto;
import br.com.smart_parking.parking.core.port.out.ParkingPortOut;
import br.com.smart_parking.parking.core.port.out.SpacePortOut;
import br.com.smart_parking.parking.core.port.out.dto.SpaceResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class SpaceService implements SpacePortIn {

    private final ParkingPortOut parkingPortOut;
    private final SpacePortOut spacePortOut;
    private final SpaceWebMapper mapper;

    @Override
    public List<SpaceResponseDto> createSpaces(UUID parkingId, List<SpaceRequestDto> request) {
        if (request == null || request.isEmpty()) {
            throw new BusinessException("A lista de vagas não pode estar vazia.");
        }
        Parking parking = getParking(parkingId);
        List<Space> existing = spacePortOut.findByParkingId(parkingId);

        Set<String> existingCodes = existing.stream().map(Space::getCode).collect(Collectors.toSet());
        Set<String> newCodes = new HashSet<>();
        List<Space> spacesToSave = new ArrayList<>();

        for (SpaceRequestDto item : request) {
            if (existingCodes.contains(item.code()) || !newCodes.add(item.code())) {
                throw new BusinessException("Código de vaga duplicado: " + item.code());
            }
            spacesToSave.add(new Space(item.code(), parkingId, item.category(), item.electric(), item.preferentialType()));
        }

        List<Space> saved = spacePortOut.saveAll(spacesToSave);
        log.info("{} vaga(s) cadastrada(s) no estacionamento {}", saved.size(), parkingId);

        List<Space> all = new ArrayList<>(existing);
        all.addAll(saved);
        var compliance = QuotaCompliance.evaluate(parkingId, parking.getQuotaPolicy(), all);
        if (!compliance.compliant()) {
            log.warn("Estacionamento {} fora da cota mínima de vagas: {}", parkingId, compliance.items());
        }

        return saved.stream().map(mapper::toResponse).toList();
    }

    @Override
    public List<SpaceResponseDto> listSpaces(SpaceFilter filter) {
        return spacePortOut.findAll(filter).stream().map(mapper::toResponse).toList();
    }

    @Override
    public SpaceResponseDto findSpace(UUID id) {
        return mapper.toResponse(getSpace(id));
    }

    @Override
    public SpaceResponseDto updateSpace(UUID id, SpaceUpdateRequestDto request) {
        var space = getSpace(id);
        space.update(request.category(), request.electric(), request.preferentialType());
        spacePortOut.save(space);
        log.info("Vaga atualizada: id={}, codigo={}", id, space.getCode());
        return mapper.toResponse(space);
    }

    @Override
    public void inactivateSpace(UUID id) {
        var space = getSpace(id);
        space.inactivate();
        spacePortOut.save(space);
        log.info("Vaga desativada: id={}, codigo={}", id, space.getCode());
    }

    @Override
    public SpaceResponseDto allocateSpace(SpaceAllocationRequestDto request) {
        Parking parking = getParking(request.parkingId());
        var allocation = new SpaceAllocation(request.parkingId(), request.category(), request.electric(),
                request.preferentialType(), request.subscriber());

        if (!allocation.subscriber()) {
            validateSubscriberReservation(parking, allocation);
        }

        Optional<Space> occupied = Optional.empty();
        for (SpaceAllocation.SpaceProfile profile : allocation.compatibleProfiles()) {
            occupied = spacePortOut.occupyFirstAvailable(allocation.parkingId(), allocation.category(),
                    profile.electric(), profile.preferentialType());
            if (occupied.isPresent()) {
                break;
            }
        }

        Space space = occupied.orElseThrow(() -> new BusinessException(
                "Não há vagas disponíveis para a categoria " + allocation.category().getLabel() + " neste estacionamento."));
        log.info("Vaga alocada: estacionamento={}, vaga={}, categoria={}, assinante={}",
                parking.getId(), space.getCode(), space.getCategory(), allocation.subscriber());
        return mapper.toResponse(space);
    }

    @Override
    public void releaseSpace(UUID id) {
        var space = getSpace(id);
        space.release();
        spacePortOut.save(space);
        log.info("Vaga liberada: id={}, codigo={}", id, space.getCode());
    }

    private void validateSubscriberReservation(Parking parking, SpaceAllocation allocation) {
        long active = spacePortOut.countActive(parking.getId(), allocation.category());
        long available = spacePortOut.countAvailable(parking.getId(), allocation.category());
        int reserved = parking.getQuotaPolicy().reservedForSubscribers((int) active);
        if (available <= reserved) {
            throw new BusinessException("As vagas disponíveis para a categoria " + allocation.category().getLabel()
                    + " estão reservadas para assinantes.");
        }
    }

    private Parking getParking(UUID id) {
        return parkingPortOut.findById(id)
                .orElseThrow(() -> new NotFoundException("Estacionamento com id " + id + " não encontrado."));
    }

    private Space getSpace(UUID id) {
        return spacePortOut.findById(id)
                .orElseThrow(() -> new NotFoundException("Vaga com id " + id + " não encontrada."));
    }
}
