package com.luis.yanez.deudas.gestor_deudas.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.luis.yanez.deudas.gestor_deudas.dto.IncomeDTO;
import com.luis.yanez.deudas.gestor_deudas.exception.ResourceNotFoundException;
import com.luis.yanez.deudas.gestor_deudas.models.Income;
import com.luis.yanez.deudas.gestor_deudas.repository.IncomeRepository;

@Service
public class IncomeService {

    private final IncomeRepository incomeRepository;

    public IncomeService(IncomeRepository incomeRepository) {
        this.incomeRepository = incomeRepository;
    }

    @Transactional
    public IncomeDTO createIncome(IncomeDTO incomeDTO) {
        Income income = new Income();
        income.setAmount(incomeDTO.amount());
        income.setDescription(incomeDTO.description());
        income.setIncomeDate(incomeDTO.incomeDate());
        
        Income savedIncome = incomeRepository.save(income);
        return convertToDTO(savedIncome);
    }

    @Transactional(readOnly = true)
    public List<IncomeDTO> getAllIncomes() {
        return incomeRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public IncomeDTO getIncomeById(Long id) {
        Income income = incomeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ingreso no encontrado con id: " + id));
        return convertToDTO(income);
    }

    private IncomeDTO convertToDTO(Income income) {
        return new IncomeDTO(
                income.getId(),
                income.getAmount(),
                income.getDescription(),
                income.getIncomeDate()
        );
    }
}