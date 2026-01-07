package com.ufc.nerds_patrimonio.service;

import com.ufc.nerds_patrimonio.dto.EquipmentRequestDTO;
import com.ufc.nerds_patrimonio.dto.EquipmentResponseDTO;
import com.ufc.nerds_patrimonio.exception.ResourceNotFoundException;
import com.ufc.nerds_patrimonio.exception.ValidationException;
import com.ufc.nerds_patrimonio.model.Equipment;
import com.ufc.nerds_patrimonio.repository.EquipmentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipmentServiceTest {

    @Mock
    private EquipmentRepository repository;

    @InjectMocks
    private EquipmentServiceImpl service;

    @Test
    void shouldSaveEquipmentSuccessfully() {
        EquipmentRequestDTO dto = new EquipmentRequestDTO();
        dto.setName("Gaming PC");
        dto.setType("IT");
        dto.setSerialNumber("SN-001");

        when(repository.existsBySerialNumber("SN-001")).thenReturn(false);
        when(repository.save(any(Equipment.class))).thenAnswer(invocation -> {
            Equipment savedEquipment = invocation.getArgument(0);
            savedEquipment.setId(1L);
            return savedEquipment;
        });
        EquipmentResponseDTO result = service.save(dto);
        assertNotNull(result.getId());
        assertEquals("SN-001", result.getSerialNumber());
        verify(repository, times(1)).save(any(Equipment.class));
    }

    @Test
    void shouldThrowConflictExceptionWhenSerialExists() {
        EquipmentRequestDTO dto = new EquipmentRequestDTO();
        dto.setSerialNumber("SN-DUPLICATE");
        when(repository.existsBySerialNumber("SN-DUPLICATE")).thenReturn(true);
        assertThrows(ValidationException.class, () -> service.save(dto));
        verify(repository, never()).save(any(Equipment.class));
    }

    @Test
    void shouldThrowNotFoundExceptionWhenIdDoesNotExist() {
        Long nonExistentId = 99L;
        when(repository.findById(nonExistentId)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.findById(nonExistentId));
    }
}