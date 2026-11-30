package br.com.smart_parking.parking.core.domain;

import br.com.smart_parking.parking.core.domain.enums.PreferentialType;

import java.util.List;
import java.util.UUID;

public record QuotaCompliance(
        UUID parkingId,
        int totalSpaces,
        List<Item> items
) {

    public record Item(String type, int required, int current) {

        public boolean compliant() {
            return current >= required;
        }
    }

    public boolean compliant() {
        return items.stream().allMatch(Item::compliant);
    }

    public static QuotaCompliance evaluate(UUID parkingId, QuotaPolicy policy, List<Space> spaces) {
        List<Space> active = spaces.stream().filter(Space::isActive).toList();
        int total = active.size();
        int senior = (int) active.stream().filter(s -> s.getPreferentialType() == PreferentialType.SENIOR).count();
        int disabled = (int) active.stream().filter(s -> s.getPreferentialType() == PreferentialType.DISABLED).count();
        int electric = (int) active.stream().filter(Space::isElectric).count();

        return new QuotaCompliance(parkingId, total, List.of(
                new Item("IDOSO", policy.requiredSeniorSpaces(total), senior),
                new Item("PCD", policy.requiredDisabledSpaces(total), disabled),
                new Item("ELETRICA", policy.requiredElectricSpaces(total), electric)
        ));
    }
}
