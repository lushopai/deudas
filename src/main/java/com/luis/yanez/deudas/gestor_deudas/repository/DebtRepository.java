package com.luis.yanez.deudas.gestor_deudas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luis.yanez.deudas.gestor_deudas.models.Debt;

public interface DebtRepository extends JpaRepository<Debt,Long> {

}
