package br.com.smart_parking.pricing.core.domain;

import br.com.smart_parking.pricing.core.domain.enums.VehicleCategory;
import br.com.smart_parking.pricing.core.domain.exception.BusinessException;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@EqualsAndHashCode(of = "id")
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PriceTable {

    private UUID id;
    private VehicleCategory category;
    private boolean electric;
    private BigDecimal fractionPrice;
    private int fractionMinutes;
    private int toleranceMinutes;
    private BigDecimal dailyCap;
    private BigDecimal overnightPrice;
    private LocalTime overnightStart;
    private LocalTime overnightEnd;
    private LocalDateTime updatedAt;

    public PriceTable(VehicleCategory category, boolean electric, BigDecimal fractionPrice, int fractionMinutes,
                      int toleranceMinutes, BigDecimal dailyCap, BigDecimal overnightPrice,
                      LocalTime overnightStart, LocalTime overnightEnd) {
        this.id = UUID.randomUUID();
        this.category = category;
        this.electric = electric;
        apply(fractionPrice, fractionMinutes, toleranceMinutes, dailyCap, overnightPrice, overnightStart, overnightEnd);
    }

    public void update(BigDecimal fractionPrice, int fractionMinutes, int toleranceMinutes, BigDecimal dailyCap,
                       BigDecimal overnightPrice, LocalTime overnightStart, LocalTime overnightEnd) {
        apply(fractionPrice, fractionMinutes, toleranceMinutes, dailyCap, overnightPrice, overnightStart, overnightEnd);
    }

    private void apply(BigDecimal fractionPrice, int fractionMinutes, int toleranceMinutes, BigDecimal dailyCap,
                       BigDecimal overnightPrice, LocalTime overnightStart, LocalTime overnightEnd) {
        if (fractionPrice == null || fractionPrice.signum() <= 0) {
            throw new BusinessException("O valor da fração deve ser maior que zero.");
        }
        if (fractionMinutes <= 0) {
            throw new BusinessException("A duração da fração deve ser maior que zero.");
        }
        if (toleranceMinutes < 0) {
            throw new BusinessException("A tolerância não pode ser negativa.");
        }
        if (dailyCap == null || dailyCap.compareTo(fractionPrice) < 0) {
            throw new BusinessException("O teto da diária deve ser maior ou igual ao valor da fração.");
        }
        if (overnightPrice == null || overnightPrice.signum() <= 0 || overnightStart == null || overnightEnd == null) {
            throw new BusinessException("Valor e horários do pernoite são obrigatórios.");
        }
        this.fractionPrice = fractionPrice;
        this.fractionMinutes = fractionMinutes;
        this.toleranceMinutes = toleranceMinutes;
        this.dailyCap = dailyCap;
        this.overnightPrice = overnightPrice;
        this.overnightStart = overnightStart;
        this.overnightEnd = overnightEnd;
        this.updatedAt = LocalDateTime.now();
    }
}
