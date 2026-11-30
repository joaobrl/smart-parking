package br.com.smart_parking.subscription.core.domain;

import br.com.smart_parking.subscription.core.domain.exception.BusinessException;

import java.util.Locale;
import java.util.regex.Pattern;

public final class LicensePlate {

    /** Accepts both the old Brazilian format (ABC1234) and the Mercosul one (ABC1D23). */
    private static final Pattern FORMAT = Pattern.compile("[A-Z]{3}[0-9][A-Z0-9][0-9]{2}");

    private LicensePlate() {
    }

    public static String normalize(String value) {
        if (value == null) {
            throw new BusinessException("A placa do veículo é obrigatória.");
        }
        String normalized = value.replace("-", "").replace(" ", "").toUpperCase(Locale.ROOT);
        if (!FORMAT.matcher(normalized).matches()) {
            throw new BusinessException("Placa inválida: " + value + ". Use o formato ABC1234 ou ABC1D23.");
        }
        return normalized;
    }
}
