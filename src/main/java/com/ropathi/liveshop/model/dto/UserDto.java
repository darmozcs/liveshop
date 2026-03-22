package com.ropathi.liveshop.model.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class UserDto {
    private Long id;
    private String nombre;
    private String password;
    private String role;
}
