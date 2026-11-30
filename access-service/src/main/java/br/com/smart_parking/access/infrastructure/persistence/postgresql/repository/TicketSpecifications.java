package br.com.smart_parking.access.infrastructure.persistence.postgresql.repository;

import br.com.smart_parking.access.core.domain.TicketFilter;
import br.com.smart_parking.access.infrastructure.persistence.postgresql.entity.TicketEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public final class TicketSpecifications {

    private TicketSpecifications() {
    }

    public static Specification<TicketEntity> fromFilter(TicketFilter filter) {
        return (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (filter.status() != null) {
                predicates.add(builder.equal(root.get("status"), filter.status()));
            }
            if (filter.category() != null) {
                predicates.add(builder.equal(root.get("category"), filter.category()));
            }
            if (filter.parkingId() != null) {
                predicates.add(builder.equal(root.get("parkingId"), filter.parkingId()));
            }
            if (filter.licensePlate() != null) {
                predicates.add(builder.equal(root.get("licensePlate"), filter.licensePlate()));
            }
            return builder.and(predicates.toArray(Predicate[]::new));
        };
    }
}
