package br.com.smart_parking.pricing.core.domain;

import br.com.smart_parking.pricing.core.domain.enums.VehicleCategory;
import br.com.smart_parking.pricing.core.domain.exception.BusinessException;

import java.time.Duration;
import java.time.LocalDateTime;

public record PricingContext(
        VehicleCategory category,
        boolean electric,
        LocalDateTime entryTime,
        LocalDateTime exitTime
) {

    public PricingContext {
        if (entryTime == null || exitTime == null) {
            throw new BusinessException("As datas de entrada e saída são obrigatórias.");
        }
        if (exitTime.isBefore(entryTime)) {
            throw new BusinessException("A data de saída não pode ser anterior à entrada.");
        }
    }

    public long durationInMinutes() {
        return Duration.between(entryTime, exitTime).toMinutes();
    }
}
