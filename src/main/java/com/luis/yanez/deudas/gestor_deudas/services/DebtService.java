package com.luis.yanez.deudas.gestor_deudas.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.luis.yanez.deudas.gestor_deudas.dto.DebtDTO;
import com.luis.yanez.deudas.gestor_deudas.exception.ResourceNotFoundException;
import com.luis.yanez.deudas.gestor_deudas.models.Debt;
import com.luis.yanez.deudas.gestor_deudas.repository.DebtRepository;

@Service
public class DebtService {

    private final DebtRepository debtRepository;

    public DebtService(DebtRepository debtRepository) {
        this.debtRepository = debtRepository;
    }

    @Transactional(readOnly = true)
    public List<DebtDTO> getAllDebts() {
        return debtRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public DebtDTO getDebtById(Long id) {
        Debt debt = debtRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Deuda no encontrada con id: " + id));
        return convertToDTO(debt);
    }

    @Transactional
    public DebtDTO createDebt(DebtDTO debtDTO) {
        Debt debt = new Debt();

        // CAMBIO: Usamos accessors () en lugar de get...()
        debt.setCreditor(debtDTO.creditor());
        debt.setDescription(debtDTO.description());
        debt.setInitialAmount(debtDTO.initialAmount());
        // Al crear, el balance actual es igual al inicial
        debt.setCurrentBalance(debtDTO.initialAmount());
        debt.setCreationDate(debtDTO.creationDate());

        Debt savedDebt = debtRepository.save(debt);
        return convertToDTO(savedDebt);
    }

    // CAMBIO: Usamos el constructor del record para el mapeo
    private DebtDTO convertToDTO(Debt debt) {
        return new DebtDTO(
                debt.getId(),
                debt.getCreditor(),
                debt.getDescription(),
                debt.getInitialAmount(),
                debt.getCurrentBalance(),
                debt.getCreationDate());
    }

}
