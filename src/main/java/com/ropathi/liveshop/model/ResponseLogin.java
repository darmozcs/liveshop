package com.ropathi.liveshop.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ResponseLogin {
    private Long id;
    private String name;
}
