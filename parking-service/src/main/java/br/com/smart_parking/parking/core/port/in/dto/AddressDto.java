package br.com.smart_parking.parking.core.port.in.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record AddressDto(
        @NotBlank(message = "A rua é obrigatória.")
        @JsonProperty("rua") String street,
        @NotBlank(message = "O número é obrigatório.")
        @JsonProperty("numero") String number,
        @NotBlank(message = "O bairro é obrigatório.")
        @JsonProperty("bairro") String neighborhood,
        @NotBlank(message = "A cidade é obrigatória.")
        @JsonProperty("cidade") String city,
        @NotBlank(message = "O estado é obrigatório.")
        @Pattern(regexp = "[A-Z]{2}", message = "O estado deve ser a sigla da UF com 2 letras maiúsculas.")
        @JsonProperty("estado") String state,
        @NotBlank(message = "O CEP é obrigatório.")
        @Pattern(regexp = "\\d{5}-?\\d{3}", message = "O CEP deve estar no formato 00000-000.")
        @JsonProperty("cep") String zipCode
) {
}
