package com.ropathi.liveshop.model.dto;

import lombok.Builder;
import lombok.Data;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Builder
@Data
public class SaleResponseDTO {
    private Long user;
    private Long id;
    private Double totalSale;
    private Integer totalClients;
    private Integer totalPurchases;

    private LocalDateTime dateStart;
    private LocalDateTime dateFinish;

    private Duration duration;

    private List<PurchaseResponseDTO> purchases;
}
