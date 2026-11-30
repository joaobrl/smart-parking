package br.com.smart_parking.parking.core.mapper;

import br.com.smart_parking.parking.core.domain.Space;
import br.com.smart_parking.parking.core.port.out.dto.SpaceResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SpaceWebMapper {

    SpaceResponseDto toResponse(Space space);
}
