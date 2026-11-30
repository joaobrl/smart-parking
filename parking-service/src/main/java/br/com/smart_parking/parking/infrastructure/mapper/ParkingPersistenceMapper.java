package br.com.smart_parking.parking.infrastructure.mapper;

import br.com.smart_parking.parking.core.domain.Address;
import br.com.smart_parking.parking.core.domain.Parking;
import br.com.smart_parking.parking.core.domain.QuotaPolicy;
import br.com.smart_parking.parking.infrastructure.persistence.mongodb.document.ParkingDocument;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ParkingPersistenceMapper {

    public ParkingDocument toDocument(Parking parking) {
        return new ParkingDocument(
                parking.getId().toString(),
                parking.getName(),
                toAddressDocument(parking.getAddress()),
                toQuotaDocument(parking.getQuotaPolicy()),
                parking.getCreatedAt(),
                parking.getUpdatedAt()
        );
    }

    public Parking toDomain(ParkingDocument document) {
        return new Parking(
                UUID.fromString(document.getId()),
                document.getName(),
                toAddress(document.getAddress()),
                toQuotaPolicy(document.getQuotaPolicy()),
                document.getCreatedAt(),
                document.getUpdatedAt()
        );
    }

    private ParkingDocument.AddressDocument toAddressDocument(Address address) {
        if (address == null) {
            return null;
        }
        return new ParkingDocument.AddressDocument(address.street(), address.number(), address.neighborhood(),
                address.city(), address.state(), address.zipCode());
    }

    private Address toAddress(ParkingDocument.AddressDocument document) {
        if (document == null) {
            return null;
        }
        return new Address(document.street(), document.number(), document.neighborhood(),
                document.city(), document.state(), document.zipCode());
    }

    private ParkingDocument.QuotaPolicyDocument toQuotaDocument(QuotaPolicy policy) {
        if (policy == null) {
            return null;
        }
        return new ParkingDocument.QuotaPolicyDocument(policy.seniorPercentage(), policy.disabledPercentage(),
                policy.electricPercentage(), policy.subscriberReservedPercentage());
    }

    private QuotaPolicy toQuotaPolicy(ParkingDocument.QuotaPolicyDocument document) {
        if (document == null) {
            return QuotaPolicy.defaultPolicy();
        }
        return new QuotaPolicy(document.seniorPercentage(), document.disabledPercentage(),
                document.electricPercentage(), document.subscriberReservedPercentage());
    }
}
