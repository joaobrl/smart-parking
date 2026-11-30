package br.com.smart_parking.parking.core.application.service;

import br.com.smart_parking.parking.core.domain.Parking;
import br.com.smart_parking.parking.core.domain.QuotaCompliance;
import br.com.smart_parking.parking.core.domain.exception.BusinessException;
import br.com.smart_parking.parking.core.domain.exception.NotFoundException;
import br.com.smart_parking.parking.core.mapper.ParkingWebMapper;
import br.com.smart_parking.parking.core.port.in.ParkingPortIn;
import br.com.smart_parking.parking.core.port.in.dto.ParkingRequestDto;
import br.com.smart_parking.parking.core.port.out.ParkingPortOut;
import br.com.smart_parking.parking.core.port.out.SpacePortOut;
import br.com.smart_parking.parking.core.port.out.dto.ParkingResponseDto;
import br.com.smart_parking.parking.core.port.out.dto.QuotaComplianceResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ParkingService implements ParkingPortIn {

    private final ParkingPortOut parkingPortOut;
    private final SpacePortOut spacePortOut;
    private final ParkingWebMapper mapper;

    @Override
    public ParkingResponseDto registerParking(ParkingRequestDto request) {
        if (parkingPortOut.existsByName(request.name())) {
            throw new BusinessException("Estacionamento com nome '" + request.name() + "' já existe.");
        }
        var parking = new Parking(request.name(), mapper.toDomain(request.address()), mapper.toDomain(request.quotaPolicy()));
        parkingPortOut.save(parking);
        log.info("Estacionamento cadastrado: id={}, nome={}", parking.getId(), parking.getName());
        return mapper.toResponse(parking);
    }

    @Override
    public List<ParkingResponseDto> listParkings() {
        return parkingPortOut.findAll().stream().map(mapper::toResponse).toList();
    }

    @Override
    public ParkingResponseDto findParking(UUID id) {
        return mapper.toResponse(getParking(id));
    }

    @Override
    public ParkingResponseDto updateParking(UUID id, ParkingRequestDto request) {
        var parking = getParking(id);
        if (parkingPortOut.existsByNameAndIdNot(request.name(), id)) {
            throw new BusinessException("Estacionamento com nome '" + request.name() + "' já existe.");
        }
        parking.update(request.name(), mapper.toDomain(request.address()), mapper.toDomain(request.quotaPolicy()));
        parkingPortOut.save(parking);
        log.info("Estacionamento atualizado: id={}", id);
        return mapper.toResponse(parking);
    }

    @Override
    public QuotaComplianceResponseDto checkCompliance(UUID id) {
        var parking = getParking(id);
        var compliance = QuotaCompliance.evaluate(id, parking.getQuotaPolicy(), spacePortOut.findByParkingId(id));
        return mapper.toResponse(compliance);
    }

    private Parking getParking(UUID id) {
        return parkingPortOut.findById(id)
                .orElseThrow(() -> new NotFoundException("Estacionamento com id " + id + " não encontrado."));
    }
}
