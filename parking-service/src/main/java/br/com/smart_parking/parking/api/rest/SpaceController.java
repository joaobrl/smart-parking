package br.com.smart_parking.parking.api.rest;

import br.com.smart_parking.parking.core.port.in.dto.SpaceAllocationRequestDto;
import br.com.smart_parking.parking.core.port.in.dto.SpaceRequestDto;
import br.com.smart_parking.parking.core.port.in.dto.SpaceUpdateRequestDto;
import br.com.smart_parking.parking.core.port.out.dto.SpaceResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.UUID;

@RequestMapping("/smart-parking")
public interface SpaceController {

    @PostMapping("/estacionamentos/{id}/vagas")
    ResponseEntity<List<SpaceResponseDto>> createSpaces(@PathVariable("id") UUID parkingId,
                                                        @RequestBody List<@Valid SpaceRequestDto> request);

    @GetMapping("/vagas")
    ResponseEntity<List<SpaceResponseDto>> listSpaces(@RequestParam(name = "estacionamento_id", required = false) UUID parkingId,
                                                      @RequestParam(name = "categoria", required = false) String category,
                                                      @RequestParam(name = "status", required = false) String status,
                                                      @RequestParam(name = "eletrica", required = false) Boolean electric,
                                                      @RequestParam(name = "preferencial", required = false) String preferentialType);

    @GetMapping("/vagas/{id}")
    ResponseEntity<SpaceResponseDto> findSpace(@PathVariable UUID id);

    @PatchMapping("/vagas/{id}")
    ResponseEntity<SpaceResponseDto> updateSpace(@PathVariable UUID id, @RequestBody SpaceUpdateRequestDto request);

    @DeleteMapping("/vagas/{id}")
    ResponseEntity<Void> inactivateSpace(@PathVariable UUID id);

    @PostMapping("/vagas/alocacao")
    ResponseEntity<SpaceResponseDto> allocateSpace(@Valid @RequestBody SpaceAllocationRequestDto request);

    @PatchMapping("/vagas/{id}/liberacao")
    ResponseEntity<Void> releaseSpace(@PathVariable UUID id);
}
