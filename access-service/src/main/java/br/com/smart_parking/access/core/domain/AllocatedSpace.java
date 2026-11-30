package br.com.smart_parking.access.core.domain;

import java.util.UUID;

public record AllocatedSpace(
        UUID id,
        String code,
        boolean electric
) {
}
