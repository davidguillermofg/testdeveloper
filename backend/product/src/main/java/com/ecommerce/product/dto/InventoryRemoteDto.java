package com.ecommerce.product.dto;

import lombok.Data;

@Data
public class InventoryRemoteDto {
    private String productId;
    private int stock;
}