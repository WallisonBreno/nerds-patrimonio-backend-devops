package com.ufc.nerds_patrimonio.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EquipmentRequestDTO {

    @NotBlank(message = "O nome é obrigatório")
    private String name;

    @NotBlank(message = "O tipo é obrigatório")
    private String type;

    @NotBlank(message = "O número de série é obrigatório")
    private String serialNumber;
}