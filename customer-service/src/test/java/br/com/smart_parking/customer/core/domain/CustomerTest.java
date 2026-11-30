package br.com.smart_parking.customer.core.domain;

import br.com.smart_parking.customer.core.domain.enums.PreferentialType;
import br.com.smart_parking.customer.core.domain.exception.BusinessException;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CustomerTest {

    private static final LocalDate TODAY = LocalDate.of(2026, 11, 30);
    private static final String VALID_CPF = "529.982.247-25";

    @Test
    void shouldNormalizeValidCpf() {
        assertEquals("52998224725", Cpf.normalize(VALID_CPF));
    }

    @Test
    void shouldRejectInvalidCpf() {
        assertThrows(BusinessException.class, () -> Cpf.normalize("529.982.247-26"));
        assertThrows(BusinessException.class, () -> Cpf.normalize("111.111.111-11"));
    }

    @Test
    void shouldBeSeniorFromSixtyYearsOld() {
        var customer = new Customer("Maria", VALID_CPF, "maria@email.com", null, TODAY.minusYears(60), null);

        assertEquals(PreferentialType.SENIOR, customer.preferentialType(TODAY));
    }

    @Test
    void shouldNotBeSeniorOneDayBeforeSixty() {
        var customer = new Customer("Maria", VALID_CPF, "maria@email.com", null, TODAY.minusYears(60).plusDays(1), null);

        assertEquals(PreferentialType.NONE, customer.preferentialType(TODAY));
    }

    @Test
    void shouldPrioritizeDisabilityCredential() {
        var customer = new Customer("João", VALID_CPF, "joao@email.com", null, TODAY.minusYears(70), "SP-123456");

        assertEquals(PreferentialType.DISABLED, customer.preferentialType(TODAY));
    }
}
