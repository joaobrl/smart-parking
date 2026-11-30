package br.com.smart_parking.parking.api.rest;

import br.com.smart_parking.parking.core.port.in.dto.ParkingRequestDto;
import br.com.smart_parking.parking.core.port.out.dto.ParkingResponseDto;
import br.com.smart_parking.parking.core.port.out.dto.QuotaComplianceResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.UUID;

@RequestMapping("/smart-parking/estacionamentos")
public interface ParkingController {

    @PostMapping
    ResponseEntity<ParkingResponseDto> registerParking(@Valid @RequestBody ParkingRequestDto request, UriComponentsBuilder uri);

    @GetMapping
    ResponseEntity<List<ParkingResponseDto>> listParkings();

    @GetMapping("/{id}")
    ResponseEntity<ParkingResponseDto> findParking(@PathVariable UUID id);

    @PutMapping("/{id}")
    ResponseEntity<ParkingResponseDto> updateParking(@PathVariable UUID id, @Valid @RequestBody ParkingRequestDto request);

    @GetMapping("/{id}/conformidade")
    ResponseEntity<QuotaComplianceResponseDto> checkCompliance(@PathVariable UUID id);
}
