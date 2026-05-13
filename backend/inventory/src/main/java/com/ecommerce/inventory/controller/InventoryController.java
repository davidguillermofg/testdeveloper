
package com.ecommerce.inventory.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.inventory.dto.InventoryResponse;
import com.ecommerce.inventory.service.InventoryStore;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final InventoryStore inventoryStore;

    @GetMapping("/{productId}")
    public ResponseEntity<InventoryResponse> getProductId(@PathVariable String productId){
            return inventoryStore.getStock(productId)
            .map(s->ResponseEntity.ok(new InventoryResponse(productId,s)))
            .orElse(ResponseEntity.notFound().build());
    }
}
