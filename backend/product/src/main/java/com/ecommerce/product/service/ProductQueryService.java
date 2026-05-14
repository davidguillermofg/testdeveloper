package com.ecommerce.product.service;

import com.ecommerce.product.client.InventoryApiClient;
import com.ecommerce.product.dto.ProductSearchResponse;
import com.ecommerce.product.entity.Product;
import com.ecommerce.product.repository.ProductRepository;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class ProductQueryService {

    private static final String AVAILABLE = "AVAILABLE";
    private static final String OUT_OF_STOCK = "OUT_OF_STOCK";
    private static final String UNAVAILABLE = "UNAVAILABLE";

    private final ProductRepository productRepository;
    private final InventoryApiClient inventoryApiClient;

    public List<ProductSearchResponse> searchByKeyword(String query) {
        if (!StringUtils.hasText(query)) {
            return List.of();
        }
        String q = query.trim();
        Set<String> seen = new LinkedHashSet<>();
        List<Product> merged = new ArrayList<>();
        for (Product p : productRepository.findByActiveTrueAndNameContainingIgnoreCase(q)) {
            if (seen.add(p.getId())) {
                merged.add(p);
            }
        }
        for (Product p : productRepository.findByActiveTrueAndDescriptionContainingIgnoreCase(q)) {
            if (seen.add(p.getId())) {
                merged.add(p);
            }
        }
        return merged.stream().map(this::toResponse).toList();
    }

    private ProductSearchResponse toResponse(Product p) {
        return inventoryApiClient
                .getStock(p.getId())
                .map(stock -> buildWithStock(p, stock))
                .orElseGet(() -> buildUnavailable(p));
    }

    private ProductSearchResponse buildWithStock(Product p, int stock) {
        String status = stock > 0 ? AVAILABLE : OUT_OF_STOCK;
        return ProductSearchResponse.builder()
                .id(p.getId())
                .name(p.getName())
                .description(p.getDescription())
                .price(p.getPrice())
                .stock(stock)
                .inventoryStatus(status)
                .build();
    }

    private ProductSearchResponse buildUnavailable(Product p) {
        return ProductSearchResponse.builder()
                .id(p.getId())
                .name(p.getName())
                .description(p.getDescription())
                .price(p.getPrice())
                .stock(null)
                .inventoryStatus(UNAVAILABLE)
                .build();
    }
}