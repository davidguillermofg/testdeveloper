package com.ecommerce.product.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "inventory")
public class InventoryProperties {

    private String baseUrl = "http://localhost:8082";
}