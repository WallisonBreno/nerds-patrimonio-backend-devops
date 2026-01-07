package com.ufc.nerds_patrimonio.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufc.nerds_patrimonio.dto.EquipmentRequestDTO;
import com.ufc.nerds_patrimonio.dto.EquipmentResponseDTO;
import com.ufc.nerds_patrimonio.exception.ResourceNotFoundException;
import com.ufc.nerds_patrimonio.model.Equipment;
import com.ufc.nerds_patrimonio.service.EquipmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EquipmentController.class)
class EquipmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private EquipmentService service;

    @Test
    void shouldReturn201CreatedWhenSavingValidEquipment() throws Exception {
        EquipmentRequestDTO request = new EquipmentRequestDTO();
        request.setName("Mouse");
        request.setType("IT");
        request.setSerialNumber("MS-1");

        EquipmentResponseDTO response = new EquipmentResponseDTO(new Equipment(1L, "Mouse", "IT", "MS-1"));
        
        when(service.save(any(EquipmentRequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/equipment")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Mouse"));
    }

    @Test
    void shouldReturn404NotFoundWhenIdDoesNotExist() throws Exception {
        Long invalidId = 99L;
        when(service.findById(invalidId)).thenThrow(new ResourceNotFoundException("Not found"));

        mockMvc.perform(get("/api/equipment/{id}", invalidId))
                .andExpect(status().isNotFound());
    }
}