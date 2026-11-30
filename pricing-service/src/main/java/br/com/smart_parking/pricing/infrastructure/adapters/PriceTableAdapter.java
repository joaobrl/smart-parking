package br.com.smart_parking.pricing.infrastructure.adapters;

import br.com.smart_parking.pricing.core.domain.PriceTable;
import br.com.smart_parking.pricing.core.domain.enums.VehicleCategory;
import br.com.smart_parking.pricing.core.port.out.PriceTablePortOut;
import br.com.smart_parking.pricing.infrastructure.mapper.PriceTablePersistenceMapper;
import br.com.smart_parking.pricing.infrastructure.persistence.postgresql.repository.PriceTableRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PriceTableAdapter implements PriceTablePortOut {

    private final PriceTableRepository repository;
    private final PriceTablePersistenceMapper mapper;

    @Override
    public Optional<PriceTable> findByCategoryAndElectric(VehicleCategory category, boolean electric) {
        return repository.findByCategoryAndElectric(category, electric).map(mapper::toDomain);
    }

    @Override
    public List<PriceTable> findAll() {
        return repository.findAll(Sort.by("category", "electric")).stream().map(mapper::toDomain).toList();
    }

    @Override
    public void save(PriceTable priceTable) {
        repository.save(mapper.toEntity(priceTable));
    }

    @Override
    public boolean isEmpty() {
        return repository.count() == 0;
    }
}
