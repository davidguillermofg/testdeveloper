package com.ecommerce.product.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class LegacyProductInput {

    @JsonProperty("Id")
    private String id;

    private String title;
    private String description;
    private String price;
    private String currency;
    private String category;
    private boolean active;
}