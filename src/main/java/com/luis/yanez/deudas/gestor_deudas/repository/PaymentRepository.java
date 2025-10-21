package com.luis.yanez.deudas.gestor_deudas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luis.yanez.deudas.gestor_deudas.models.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

}

