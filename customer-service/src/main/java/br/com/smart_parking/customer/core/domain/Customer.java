package br.com.smart_parking.customer.core.domain;

import br.com.smart_parking.customer.core.domain.enums.PreferentialType;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.UUID;

@EqualsAndHashCode(of = "id")
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Customer {

    public static final int SENIOR_AGE = 60;

    private UUID id;
    private String name;
    private String cpf;
    private String email;
    private String phone;
    private LocalDate birthDate;
    private String disabilityCredential;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Customer(String name, String cpf, String email, String phone, LocalDate birthDate, String disabilityCredential) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.cpf = Cpf.normalize(cpf);
        this.email = email.toLowerCase();
        this.phone = phone;
        this.birthDate = birthDate;
        this.disabilityCredential = disabilityCredential;
        this.createdAt = LocalDateTime.now();
    }

    public void update(String name, String email, String phone, LocalDate birthDate, String disabilityCredential) {
        this.name = name;
        this.email = email.toLowerCase();
        this.phone = phone;
        this.birthDate = birthDate;
        this.disabilityCredential = disabilityCredential;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Preferential right of the customer: a disability credential takes precedence over age.
     */
    public PreferentialType preferentialType(LocalDate today) {
        if (disabilityCredential != null && !disabilityCredential.isBlank()) {
            return PreferentialType.DISABLED;
        }
        if (birthDate != null && Period.between(birthDate, today).getYears() >= SENIOR_AGE) {
            return PreferentialType.SENIOR;
        }
        return PreferentialType.NONE;
    }
}
