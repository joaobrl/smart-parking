package br.com.smart_parking.parking.infrastructure.persistence.mongodb.document;

import br.com.smart_parking.parking.core.domain.enums.PreferentialType;
import br.com.smart_parking.parking.core.domain.enums.SpaceStatus;
import br.com.smart_parking.parking.core.domain.enums.VehicleCategory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "spaces")
@CompoundIndex(name = "parking_code_unique", def = "{'parkingId': 1, 'code': 1}", unique = true)
public class SpaceDocument {

    @Id
    private String id;
    private String code;
    private String parkingId;
    private VehicleCategory category;
    private boolean electric;
    private PreferentialType preferentialType;
    private SpaceStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
