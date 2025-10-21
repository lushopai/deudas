package com.luis.yanez.deudas.gestor_deudas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.luis.yanez.deudas.gestor_deudas.dto.DebtDTO;
import com.luis.yanez.deudas.gestor_deudas.services.DebtService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/debts")
public class DebtController {

    private final DebtService debtService;

    public DebtController(DebtService debtService) {
        this.debtService = debtService;
    }

    @PostMapping
    public ResponseEntity<DebtDTO> createDebt(@Valid @RequestBody DebtDTO debtDTO) {
        DebtDTO createdDebt = debtService.createDebt(debtDTO);
        return new ResponseEntity<>(createdDebt, HttpStatus.CREATED); 
    }

    @GetMapping
    public ResponseEntity<List<DebtDTO>> getAllDebts() {
        return ResponseEntity.ok(debtService.getAllDebts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DebtDTO> getDebtById(@PathVariable Long id) {
        return ResponseEntity.ok(debtService.getDebtById(id));
    }
}