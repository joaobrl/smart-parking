package br.com.smart_parking.parking.api.rest;

import br.com.smart_parking.parking.core.port.in.ParkingPortIn;
import br.com.smart_parking.parking.core.port.in.dto.ParkingRequestDto;
import br.com.smart_parking.parking.core.port.out.dto.ParkingResponseDto;
import br.com.smart_parking.parking.core.port.out.dto.QuotaComplianceResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class ParkingControllerImpl implements ParkingController {

    private final ParkingPortIn parkingPortIn;

    @Override
    public ResponseEntity<ParkingResponseDto> registerParking(ParkingRequestDto request, UriComponentsBuilder uriBuilder) {
        var parking = parkingPortIn.registerParking(request);
        var uri = uriBuilder.path("/smart-parking/estacionamentos/{id}").buildAndExpand(parking.id()).toUri();
        return ResponseEntity.created(uri).body(parking);
    }

    @Override
    public ResponseEntity<List<ParkingResponseDto>> listParkings() {
        return ResponseEntity.ok(parkingPortIn.listParkings());
    }

    @Override
    public ResponseEntity<ParkingResponseDto> findParking(UUID id) {
        return ResponseEntity.ok(parkingPortIn.findParking(id));
    }

    @Override
    public ResponseEntity<ParkingResponseDto> updateParking(UUID id, ParkingRequestDto request) {
        return ResponseEntity.ok(parkingPortIn.updateParking(id, request));
    }

    @Override
    public ResponseEntity<QuotaComplianceResponseDto> checkCompliance(UUID id) {
        return ResponseEntity.ok(parkingPortIn.checkCompliance(id));
    }
}
