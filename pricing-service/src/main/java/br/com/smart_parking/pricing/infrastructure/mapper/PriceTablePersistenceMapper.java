package br.com.smart_parking.pricing.infrastructure.mapper;

import br.com.smart_parking.pricing.core.domain.PriceTable;
import br.com.smart_parking.pricing.infrastructure.persistence.postgresql.entity.PriceTableEntity;
import org.springframework.stereotype.Component;

@Component
public class PriceTablePersistenceMapper {

    public PriceTableEntity toEntity(PriceTable table) {
        var entity = new PriceTableEntity();
        entity.setId(table.getId());
        entity.setCategory(table.getCategory());
        entity.setElectric(table.isElectric());
        entity.setFractionPrice(table.getFractionPrice());
        entity.setFractionMinutes(table.getFractionMinutes());
        entity.setToleranceMinutes(table.getToleranceMinutes());
        entity.setDailyCap(table.getDailyCap());
        entity.setOvernightPrice(table.getOvernightPrice());
        entity.setOvernightStart(table.getOvernightStart());
        entity.setOvernightEnd(table.getOvernightEnd());
        entity.setUpdatedAt(table.getUpdatedAt());
        return entity;
    }

    public PriceTable toDomain(PriceTableEntity entity) {
        return new PriceTable(
                entity.getId(),
                entity.getCategory(),
                entity.isElectric(),
                entity.getFractionPrice(),
                entity.getFractionMinutes(),
                entity.getToleranceMinutes(),
                entity.getDailyCap(),
                entity.getOvernightPrice(),
                entity.getOvernightStart(),
                entity.getOvernightEnd(),
                entity.getUpdatedAt()
        );
    }
}
