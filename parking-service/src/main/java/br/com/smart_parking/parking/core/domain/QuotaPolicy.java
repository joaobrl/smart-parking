package br.com.smart_parking.parking.core.domain;

import br.com.smart_parking.parking.core.domain.exception.BusinessException;

public record QuotaPolicy(
        int seniorPercentage,
        int disabledPercentage,
        int electricPercentage,
        int subscriberReservedPercentage
) {

    public static final int MIN_SENIOR_PERCENTAGE = 5;
    public static final int MIN_DISABLED_PERCENTAGE = 2;

    public QuotaPolicy {
        if (seniorPercentage < MIN_SENIOR_PERCENTAGE) {
            throw new BusinessException("O percentual de vagas para idosos deve ser no mínimo " + MIN_SENIOR_PERCENTAGE + "% (Lei 10.741/2003).");
        }
        if (disabledPercentage < MIN_DISABLED_PERCENTAGE) {
            throw new BusinessException("O percentual de vagas para PcD deve ser no mínimo " + MIN_DISABLED_PERCENTAGE + "% (Lei 13.146/2015).");
        }
        if (electricPercentage < 0 || subscriberReservedPercentage < 0) {
            throw new BusinessException("Os percentuais de vagas não podem ser negativos.");
        }
        if (seniorPercentage + disabledPercentage + electricPercentage > 100) {
            throw new BusinessException("A soma dos percentuais de vagas idoso, PcD e elétrica não pode ultrapassar 100%.");
        }
        if (subscriberReservedPercentage > 100) {
            throw new BusinessException("O percentual de reserva para assinantes não pode ultrapassar 100%.");
        }
    }

    public static QuotaPolicy defaultPolicy() {
        return new QuotaPolicy(MIN_SENIOR_PERCENTAGE, MIN_DISABLED_PERCENTAGE, 0, 0);
    }

    public int requiredSeniorSpaces(int totalSpaces) {
        return percentageOf(totalSpaces, seniorPercentage);
    }

    public int requiredDisabledSpaces(int totalSpaces) {
        return totalSpaces == 0 ? 0 : Math.max(1, percentageOf(totalSpaces, disabledPercentage));
    }

    public int requiredElectricSpaces(int totalSpaces) {
        return percentageOf(totalSpaces, electricPercentage);
    }

    public int reservedForSubscribers(int totalSpaces) {
        return percentageOf(totalSpaces, subscriberReservedPercentage);
    }

    private static int percentageOf(int total, int percentage) {
        return (int) Math.ceil(total * percentage / 100.0);
    }
}
