package br.com.smart_parking.parking.core.port.in;

import br.com.smart_parking.parking.core.domain.SpaceFilter;
import br.com.smart_parking.parking.core.port.in.dto.SpaceAllocationRequestDto;
import br.com.smart_parking.parking.core.port.in.dto.SpaceRequestDto;
import br.com.smart_parking.parking.core.port.in.dto.SpaceUpdateRequestDto;
import br.com.smart_parking.parking.core.port.out.dto.SpaceResponseDto;

import java.util.List;
import java.util.UUID;

public interface SpacePortIn {

    List<SpaceResponseDto> createSpaces(UUID parkingId, List<SpaceRequestDto> request);

    List<SpaceResponseDto> listSpaces(SpaceFilter filter);

    SpaceResponseDto findSpace(UUID id);

    SpaceResponseDto updateSpace(UUID id, SpaceUpdateRequestDto request);

    void inactivateSpace(UUID id);

    SpaceResponseDto allocateSpace(SpaceAllocationRequestDto request);

    void releaseSpace(UUID id);
}
