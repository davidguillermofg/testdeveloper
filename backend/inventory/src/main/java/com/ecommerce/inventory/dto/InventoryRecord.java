package com.ecommerce.inventory.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class InventoryRecord {
   @JsonProperty("productId")
   private String productId;
   private int stock;
}
