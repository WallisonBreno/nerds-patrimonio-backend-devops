package com.ufc.nerds_patrimonio.dto;

import com.ufc.nerds_patrimonio.model.Equipment;
import lombok.Data;

@Data
public class EquipmentResponseDTO {
    private Long id;
    private String name;
    private String type;
    private String serialNumber;

    public EquipmentResponseDTO(Equipment equipment) {
        this.id = equipment.getId();
        this.name = equipment.getName();
        this.type = equipment.getType();
        this.serialNumber = equipment.getSerialNumber();
    }
}