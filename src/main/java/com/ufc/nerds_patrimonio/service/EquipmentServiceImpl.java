package com.ufc.nerds_patrimonio.service;

import com.ufc.nerds_patrimonio.dto.EquipmentRequestDTO;
import com.ufc.nerds_patrimonio.dto.EquipmentResponseDTO;
import com.ufc.nerds_patrimonio.exception.ResourceNotFoundException;
import com.ufc.nerds_patrimonio.exception.ValidationException;
import com.ufc.nerds_patrimonio.model.Equipment;
import com.ufc.nerds_patrimonio.repository.EquipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class EquipmentServiceImpl implements EquipmentService {

    @Autowired
    private EquipmentRepository repository;

    @Override
    public EquipmentResponseDTO save(EquipmentRequestDTO dto) {
        if (repository.existsBySerialNumber(dto.getSerialNumber())) {
            throw new ValidationException("Já existe um equipamento cadastrado com este número de série.");
        }
        
        Equipment equipment = new Equipment();
        equipment.setName(dto.getName());
        equipment.setType(dto.getType());
        equipment.setSerialNumber(dto.getSerialNumber());

        repository.save(equipment);
        return new EquipmentResponseDTO(equipment);
    }

    @Override
    public Page<EquipmentResponseDTO> getAll(Pageable pageable) {
        return repository.findAll(pageable).map(EquipmentResponseDTO::new);
    }

    @Override
    public EquipmentResponseDTO findById(Long id) {
        Equipment equipment = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipamento não encontrado."));
        return new EquipmentResponseDTO(equipment);
    }

    @Override
    public EquipmentResponseDTO update(Long id, EquipmentRequestDTO dto) {
        Equipment existingEquipment = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipamento não encontrado."));

        if (!existingEquipment.getSerialNumber().equals(dto.getSerialNumber()) && 
             repository.existsBySerialNumber(dto.getSerialNumber())) {
            throw new ValidationException("Número de série já pertence a outro equipamento.");
        }

        existingEquipment.setName(dto.getName());
        existingEquipment.setType(dto.getType());
        existingEquipment.setSerialNumber(dto.getSerialNumber());
        
        repository.save(existingEquipment);
        return new EquipmentResponseDTO(existingEquipment);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Equipamento não encontrado para exclusão.");
        }
        repository.deleteById(id);
    }
}