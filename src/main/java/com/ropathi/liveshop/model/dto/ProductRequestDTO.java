package com.ropathi.liveshop.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ProductRequestDTO {
    @JsonProperty("code")
    private String codigo;
    @JsonProperty("price")
    private Integer precio;
    private String color;
}
