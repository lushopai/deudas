package com.luis.yanez.deudas.gestor_deudas.models;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "debts")
public class Debt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String creditor;

    @Column(length = 255)
    private String description;

    @Column(nullable = false, name = "initial_amount")
    private BigDecimal initialAmount;

    @Column(nullable = false, name = "current_balance")
    private BigDecimal currentBalance;

    @Column(nullable = false, name = "creation_date")
    private LocalDate creationDate;

    // Relación: Una Deuda (Debt) tiene muchos Pagos (Payment)
    // mappedBy = "debt" le dice a JPA que la entidad 'Payment' es la dueña de la relación
    // (allí está el @ManyToOne y la columna FK).
    // FetchType.LAZY es una buena práctica para no cargar todos los pagos a menos que se pidan.
    @OneToMany(mappedBy = "debt", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Payment> payments;
}