package br.com.smart_parking.parking.core.mapper;

import br.com.smart_parking.parking.core.domain.Address;
import br.com.smart_parking.parking.core.domain.Parking;
import br.com.smart_parking.parking.core.domain.QuotaCompliance;
import br.com.smart_parking.parking.core.domain.QuotaPolicy;
import br.com.smart_parking.parking.core.port.in.dto.AddressDto;
import br.com.smart_parking.parking.core.port.in.dto.QuotaPolicyDto;
import br.com.smart_parking.parking.core.port.out.dto.ParkingResponseDto;
import br.com.smart_parking.parking.core.port.out.dto.QuotaComplianceResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ParkingWebMapper {

    ParkingResponseDto toResponse(Parking parking);

    Address toDomain(AddressDto addressDto);

    QuotaPolicyDto toDto(QuotaPolicy quotaPolicy);

    default QuotaPolicy toDomain(QuotaPolicyDto dto) {
        if (dto == null) {
            return null;
        }
        QuotaPolicy defaults = QuotaPolicy.defaultPolicy();
        return new QuotaPolicy(
                dto.seniorPercentage() == null ? defaults.seniorPercentage() : dto.seniorPercentage(),
                dto.disabledPercentage() == null ? defaults.disabledPercentage() : dto.disabledPercentage(),
                dto.electricPercentage() == null ? defaults.electricPercentage() : dto.electricPercentage(),
                dto.subscriberReservedPercentage() == null ? defaults.subscriberReservedPercentage() : dto.subscriberReservedPercentage()
        );
    }

    default QuotaComplianceResponseDto toResponse(QuotaCompliance compliance) {
        return new QuotaComplianceResponseDto(
                compliance.parkingId(),
                compliance.totalSpaces(),
                compliance.compliant(),
                compliance.items().stream()
                        .map(item -> new QuotaComplianceResponseDto.ItemDto(item.type(), item.required(), item.current(), item.compliant()))
                        .toList()
        );
    }
}
