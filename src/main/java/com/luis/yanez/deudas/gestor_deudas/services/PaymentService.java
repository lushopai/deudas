package com.luis.yanez.deudas.gestor_deudas.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.luis.yanez.deudas.gestor_deudas.dto.PaymentDTO;
import com.luis.yanez.deudas.gestor_deudas.exception.ResourceNotFoundException;
import com.luis.yanez.deudas.gestor_deudas.models.Debt;
import com.luis.yanez.deudas.gestor_deudas.models.Payment;
import com.luis.yanez.deudas.gestor_deudas.repository.DebtRepository;
import com.luis.yanez.deudas.gestor_deudas.repository.PaymentRepository;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final DebtRepository debtRepository;

    public PaymentService(PaymentRepository paymentRepository, DebtRepository debtRepository) {
        this.paymentRepository = paymentRepository;
        this.debtRepository = debtRepository;
    }

    @Transactional(readOnly = true)
    public List<PaymentDTO> getAllPayments() {
        return paymentRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public PaymentDTO createPayment(PaymentDTO paymentDTO) {
        // CAMBIO: Usamos .debtId()
        Debt debt = debtRepository.findById(paymentDTO.debtId())
                .orElseThrow(() -> new ResourceNotFoundException("Deuda no encontrada con id: " + paymentDTO.debtId()));

        Payment payment = new Payment();
        // CAMBIO: Usamos .amount() y .paymentDate()
        payment.setAmount(paymentDTO.amount());
        payment.setPaymentDate(paymentDTO.paymentDate());
        payment.setDebt(debt); 

        BigDecimal newBalance = debt.getCurrentBalance().subtract(payment.getAmount());
        debt.setCurrentBalance(newBalance);
        
        Payment savedPayment = paymentRepository.save(payment);

        return convertToDTO(savedPayment);
    }

    // CAMBIO: Usamos el constructor del record
    private PaymentDTO convertToDTO(Payment payment) {
        return new PaymentDTO(
                payment.getId(),
                payment.getAmount(),
                payment.getPaymentDate(),
                payment.getDebt().getId(),
                payment.getDebt().getDescription()
        );
    }
}