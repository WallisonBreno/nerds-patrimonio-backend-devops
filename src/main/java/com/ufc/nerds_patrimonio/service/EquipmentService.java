package com.ufc.nerds_patrimonio.service;

import com.ufc.nerds_patrimonio.dto.EquipmentRequestDTO;
import com.ufc.nerds_patrimonio.dto.EquipmentResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EquipmentService {
    EquipmentResponseDTO save(EquipmentRequestDTO dto);
    
    Page<EquipmentResponseDTO> getAll(Pageable pageable);
    
    EquipmentResponseDTO findById(Long id);
    EquipmentResponseDTO update(Long id, EquipmentRequestDTO dto);
    void delete(Long id);
}