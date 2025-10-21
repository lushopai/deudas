package com.luis.yanez.deudas.gestor_deudas.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.luis.yanez.deudas.gestor_deudas.dto.ExpenseDTO;
import com.luis.yanez.deudas.gestor_deudas.exception.ResourceNotFoundException;
import com.luis.yanez.deudas.gestor_deudas.models.Expense;
import com.luis.yanez.deudas.gestor_deudas.repository.ExpenseRepository;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    @Transactional
    public ExpenseDTO createExpense(ExpenseDTO expenseDTO) {
        Expense expense = new Expense();
        expense.setAmount(expenseDTO.amount());
        expense.setDescription(expenseDTO.description());
        expense.setCategory(expenseDTO.category());
        expense.setExpenseDate(expenseDTO.expenseDate());
        
        Expense savedExpense = expenseRepository.save(expense);
        return convertToDTO(savedExpense);
    }

    @Transactional(readOnly = true)
    public List<ExpenseDTO> getAllExpenses() {
        return expenseRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ExpenseDTO getExpenseById(Long id) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Egreso no encontrado con id: " + id));
        return convertToDTO(expense);
    }

    private ExpenseDTO convertToDTO(Expense expense) {
        return new ExpenseDTO(
                expense.getId(),
                expense.getAmount(),
                expense.getDescription(),
                expense.getCategory(),
                expense.getExpenseDate()
        );
    }
}