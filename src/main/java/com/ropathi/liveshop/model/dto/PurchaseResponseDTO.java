package com.ropathi.liveshop.model.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@Data
public class PurchaseResponseDTO {
    private Long id;
    private String status;
    private Integer totalItems;
    private Double totalSpent;

    private Long clientId;

    private List<ProductResponseDTO> products;
}