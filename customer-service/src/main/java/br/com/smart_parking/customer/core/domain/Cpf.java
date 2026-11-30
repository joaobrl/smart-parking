package br.com.smart_parking.customer.core.domain;

import br.com.smart_parking.customer.core.domain.exception.BusinessException;

public final class Cpf {

    private Cpf() {
    }

    public static String normalize(String value) {
        if (value == null) {
            throw new BusinessException("O CPF é obrigatório.");
        }
        String digits = value.replaceAll("\\D", "");
        if (!isValid(digits)) {
            throw new BusinessException("CPF inválido: " + value + ".");
        }
        return digits;
    }

    private static boolean isValid(String digits) {
        if (digits.length() != 11 || digits.chars().distinct().count() == 1) {
            return false;
        }
        return checkDigit(digits, 9) == digits.charAt(9) - '0'
                && checkDigit(digits, 10) == digits.charAt(10) - '0';
    }

    private static int checkDigit(String digits, int length) {
        int sum = 0;
        for (int i = 0; i < length; i++) {
            sum += (digits.charAt(i) - '0') * (length + 1 - i);
        }
        int remainder = (sum * 10) % 11;
        return remainder == 10 ? 0 : remainder;
    }
}
