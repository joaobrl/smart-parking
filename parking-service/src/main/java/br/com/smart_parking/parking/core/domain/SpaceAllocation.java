package br.com.smart_parking.parking.core.domain;

import br.com.smart_parking.parking.core.domain.enums.PreferentialType;
import br.com.smart_parking.parking.core.domain.enums.VehicleCategory;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public record SpaceAllocation(
        UUID parkingId,
        VehicleCategory category,
        boolean electric,
        PreferentialType preferentialType,
        boolean subscriber
) {

    public record SpaceProfile(boolean electric, PreferentialType preferentialType) {
    }

    /**
     * Electric vehicles prefer charging spaces and may fall back to regular ones;
     * non-electric vehicles never take charging spaces. Preferential drivers prefer
     * their preferential space and may fall back to regular ones.
     */
    public List<SpaceProfile> compatibleProfiles() {
        PreferentialType preferential = preferentialType == null ? PreferentialType.NONE : preferentialType;
        List<PreferentialType> preferentialOrder = preferential == PreferentialType.NONE
                ? List.of(PreferentialType.NONE)
                : List.of(preferential, PreferentialType.NONE);
        List<Boolean> electricOrder = electric ? List.of(true, false) : List.of(false);

        List<SpaceProfile> profiles = new ArrayList<>();
        for (Boolean electricSpace : electricOrder) {
            for (PreferentialType type : preferentialOrder) {
                profiles.add(new SpaceProfile(electricSpace, type));
            }
        }
        return profiles;
    }
}
