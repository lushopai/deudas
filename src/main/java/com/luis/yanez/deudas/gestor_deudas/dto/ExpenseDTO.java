package com.luis.yanez.deudas.gestor_deudas.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record ExpenseDTO(
        Long id,

        @NotNull(message = "El monto no puede ser nulo") @DecimalMin(value = "0.01", message = "El monto debe ser positivo") BigDecimal amount,

        @NotEmpty(message = "La descripción no puede estar vacía") String description,

        String category, // Opcional

        @NotNull(message = "La fecha no puede ser nula") LocalDate expenseDate) {
}