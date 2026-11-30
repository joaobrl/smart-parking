package br.com.smart_parking.parking.api.rest;

import br.com.smart_parking.parking.core.domain.SpaceFilter;
import br.com.smart_parking.parking.core.domain.enums.PreferentialType;
import br.com.smart_parking.parking.core.domain.enums.SpaceStatus;
import br.com.smart_parking.parking.core.domain.enums.VehicleCategory;
import br.com.smart_parking.parking.core.port.in.SpacePortIn;
import br.com.smart_parking.parking.core.port.in.dto.SpaceAllocationRequestDto;
import br.com.smart_parking.parking.core.port.in.dto.SpaceRequestDto;
import br.com.smart_parking.parking.core.port.in.dto.SpaceUpdateRequestDto;
import br.com.smart_parking.parking.core.port.out.dto.SpaceResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class SpaceControllerImpl implements SpaceController {

    private final SpacePortIn spacePortIn;

    @Override
    public ResponseEntity<List<SpaceResponseDto>> createSpaces(UUID parkingId, List<SpaceRequestDto> request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(spacePortIn.createSpaces(parkingId, request));
    }

    @Override
    public ResponseEntity<List<SpaceResponseDto>> listSpaces(UUID parkingId, String category, String status,
                                                             Boolean electric, String preferentialType) {
        var filter = new SpaceFilter(
                parkingId,
                category == null ? null : VehicleCategory.fromLabel(category),
                status == null ? null : SpaceStatus.fromLabel(status),
                electric,
                preferentialType == null ? null : PreferentialType.fromLabel(preferentialType)
        );
        return ResponseEntity.ok(spacePortIn.listSpaces(filter));
    }

    @Override
    public ResponseEntity<SpaceResponseDto> findSpace(UUID id) {
        return ResponseEntity.ok(spacePortIn.findSpace(id));
    }

    @Override
    public ResponseEntity<SpaceResponseDto> updateSpace(UUID id, SpaceUpdateRequestDto request) {
        return ResponseEntity.ok(spacePortIn.updateSpace(id, request));
    }

    @Override
    public ResponseEntity<Void> inactivateSpace(UUID id) {
        spacePortIn.inactivateSpace(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<SpaceResponseDto> allocateSpace(SpaceAllocationRequestDto request) {
        return ResponseEntity.ok(spacePortIn.allocateSpace(request));
    }

    @Override
    public ResponseEntity<Void> releaseSpace(UUID id) {
        spacePortIn.releaseSpace(id);
        return ResponseEntity.noContent().build();
    }
}
