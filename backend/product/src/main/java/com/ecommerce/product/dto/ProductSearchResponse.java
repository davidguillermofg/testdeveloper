package com.ecommerce.product.dto;

import java.math.BigDecimal;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class ProductSearchResponse {
    String id;
    String name;
    String description;
    BigDecimal price;
    Integer stock;
    String inventoryStatus;
}