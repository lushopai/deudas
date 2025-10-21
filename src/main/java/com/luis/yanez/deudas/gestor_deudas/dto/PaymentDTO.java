package com.luis.yanez.deudas.gestor_deudas.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record PaymentDTO(
        Long id,

        @NotNull(message = "El monto no puede ser nulo") @DecimalMin(value = "0.01", message = "El monto debe ser positivo") BigDecimal amount,

        @NotNull(message = "La fecha de pago no puede ser nula") LocalDate paymentDate,

        @NotNull(message = "El ID de la deuda (debtId) es obligatorio") Long debtId,

        String debtDescription // Para enriquecer la respuesta
) {
}