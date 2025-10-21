package com.luis.yanez.deudas.gestor_deudas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luis.yanez.deudas.gestor_deudas.models.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

}
