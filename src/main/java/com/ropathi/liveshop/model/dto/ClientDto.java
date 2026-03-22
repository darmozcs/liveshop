package com.ropathi.liveshop.model.dto;

import com.ropathi.liveshop.model.entity.UserEntity;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ClientDto {
    private Long id;

    private String nombre;

    private String apodo;

    private String telefono;

    private String departamento;

    private String correo;

    private String cedula;

    private String direccion;

    private Long userId;
}
