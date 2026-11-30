package br.com.smart_parking.customer.core.port.in.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

public record CustomerRequestDto(
        @NotBlank(message = "O nome é obrigatório.")
        @JsonProperty("nome") String name,
        @NotBlank(message = "O CPF é obrigatório.")
        @JsonProperty("cpf") String cpf,
        @NotBlank(message = "O e-mail é obrigatório.")
        @Email(message = "E-mail inválido.")
        @JsonProperty("email") String email,
        @Pattern(regexp = "\\(?\\d{2}\\)?\\s?9?\\d{4}-?\\d{4}", message = "Telefone inválido. Use o formato (11) 91234-5678.")
        @JsonProperty("telefone") String phone,
        @NotNull(message = "A data de nascimento é obrigatória.")
        @Past(message = "A data de nascimento deve estar no passado.")
        @JsonProperty("data_nascimento") LocalDate birthDate,
        @JsonProperty("credencial_pcd") String disabilityCredential
) {
}
