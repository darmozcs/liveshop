package com.ropathi.liveshop.model.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ProductResponseDTO {
    private Long id;
    private String code;
    private int price;
    private String color;
}
