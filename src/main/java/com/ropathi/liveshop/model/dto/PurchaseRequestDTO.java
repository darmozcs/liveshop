package com.ropathi.liveshop.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class PurchaseRequestDTO {

    private String status;
    @JsonProperty("t_purchases")
    private Integer totalItems;
    @JsonProperty("t_spent")
    private Double totalSpent;
    @JsonProperty("client_id")
    private Long clientId;
    @JsonProperty("product")
    private List<ProductRequestDTO> products;
}
