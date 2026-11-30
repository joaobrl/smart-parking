package br.com.smart_parking.parking.core.domain;

import br.com.smart_parking.parking.core.domain.enums.PreferentialType;
import br.com.smart_parking.parking.core.domain.enums.SpaceStatus;
import br.com.smart_parking.parking.core.domain.enums.VehicleCategory;
import br.com.smart_parking.parking.core.domain.exception.BusinessException;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@EqualsAndHashCode(of = "id")
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Space {

    private UUID id;
    private String code;
    private UUID parkingId;
    private VehicleCategory category;
    private boolean electric;
    private PreferentialType preferentialType;
    private SpaceStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Space(String code, UUID parkingId, VehicleCategory category, boolean electric, PreferentialType preferentialType) {
        this.id = UUID.randomUUID();
        this.code = code;
        this.parkingId = parkingId;
        this.category = category;
        this.electric = electric;
        this.preferentialType = preferentialType == null ? PreferentialType.NONE : preferentialType;
        this.status = SpaceStatus.AVAILABLE;
        this.createdAt = LocalDateTime.now();
    }

    public void update(VehicleCategory category, Boolean electric, PreferentialType preferentialType) {
        if (status == SpaceStatus.OCCUPIED) {
            throw new BusinessException("A vaga " + code + " está ocupada e não pode ser alterada.");
        }
        if (category != null) {
            this.category = category;
        }
        if (electric != null) {
            this.electric = electric;
        }
        if (preferentialType != null) {
            this.preferentialType = preferentialType;
        }
        this.updatedAt = LocalDateTime.now();
    }

    public void inactivate() {
        if (status == SpaceStatus.OCCUPIED) {
            throw new BusinessException("A vaga " + code + " está ocupada e não pode ser desativada.");
        }
        this.status = SpaceStatus.INACTIVE;
        this.updatedAt = LocalDateTime.now();
    }

    public void release() {
        if (status != SpaceStatus.OCCUPIED) {
            throw new BusinessException("A vaga " + code + " não está ocupada.");
        }
        this.status = SpaceStatus.AVAILABLE;
        this.updatedAt = LocalDateTime.now();
    }

    public boolean isActive() {
        return status != SpaceStatus.INACTIVE;
    }
}
