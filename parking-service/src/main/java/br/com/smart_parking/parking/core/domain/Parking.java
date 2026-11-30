package br.com.smart_parking.parking.core.domain;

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
public class Parking {

    private UUID id;
    private String name;
    private Address address;
    private QuotaPolicy quotaPolicy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Parking(String name, Address address, QuotaPolicy quotaPolicy) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.address = address;
        this.quotaPolicy = quotaPolicy == null ? QuotaPolicy.defaultPolicy() : quotaPolicy;
        this.createdAt = LocalDateTime.now();
    }

    public void update(String name, Address address, QuotaPolicy quotaPolicy) {
        this.name = name;
        this.address = address;
        if (quotaPolicy != null) {
            this.quotaPolicy = quotaPolicy;
        }
        this.updatedAt = LocalDateTime.now();
    }
}
