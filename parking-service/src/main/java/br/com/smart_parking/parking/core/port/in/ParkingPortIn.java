package br.com.smart_parking.parking.core.port.in;

import br.com.smart_parking.parking.core.port.in.dto.ParkingRequestDto;
import br.com.smart_parking.parking.core.port.out.dto.ParkingResponseDto;
import br.com.smart_parking.parking.core.port.out.dto.QuotaComplianceResponseDto;

import java.util.List;
import java.util.UUID;

public interface ParkingPortIn {

    ParkingResponseDto registerParking(ParkingRequestDto request);

    List<ParkingResponseDto> listParkings();

    ParkingResponseDto findParking(UUID id);

    ParkingResponseDto updateParking(UUID id, ParkingRequestDto request);

    QuotaComplianceResponseDto checkCompliance(UUID id);
}
