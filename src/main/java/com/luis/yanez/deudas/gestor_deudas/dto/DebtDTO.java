package com.luis.yanez.deudas.gestor_deudas.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record DebtDTO(
        Long id,

        @NotEmpty(message = "El acreedor no puede estar vacío") String creditor,

        String description,

        @NotNull(message = "El monto inicial no puede ser nulo") @DecimalMin(value = "0.01", message = "El monto debe ser positivo") BigDecimal initialAmount,

        BigDecimal currentBalance, // Se calculará en el servicio al crear

        @NotNull(message = "La fecha de creación no puede ser nula") LocalDate creationDate) {
}