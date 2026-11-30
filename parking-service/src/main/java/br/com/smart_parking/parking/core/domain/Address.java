package br.com.smart_parking.parking.core.domain;

public record Address(
        String street,
        String number,
        String neighborhood,
        String city,
        String state,
        String zipCode
) {
}
