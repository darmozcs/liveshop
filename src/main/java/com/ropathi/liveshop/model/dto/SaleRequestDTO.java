package com.ropathi.liveshop.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@Data
public class SaleRequestDTO {
    @JsonProperty("user_id")
    private Long user;
    @JsonProperty("t_sale")
    private Integer totalSale;
    @JsonProperty("t_client")
    private Integer totalClients;
    @JsonProperty("t_purchases")
    private Integer totalPurchases;
    @JsonProperty("date_time_start")
    private LocalDateTime dateStart;
    @JsonProperty("date_time_finish")
    private LocalDateTime dateFinish;
    @JsonProperty("buy")
    private List<PurchaseRequestDTO> purchases;
}
