package br.com.smart_parking.parking.infrastructure.persistence.mongodb.document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "parkings")
public class ParkingDocument {

    @Id
    private String id;
    private String name;
    private AddressDocument address;
    private QuotaPolicyDocument quotaPolicy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public record AddressDocument(
            String street,
            String number,
            String neighborhood,
            String city,
            String state,
            String zipCode
    ) {
    }

    public record QuotaPolicyDocument(
            int seniorPercentage,
            int disabledPercentage,
            int electricPercentage,
            int subscriberReservedPercentage
    ) {
    }
}
