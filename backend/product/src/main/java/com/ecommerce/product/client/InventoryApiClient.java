package com.ecommerce.product.client;

import com.ecommerce.product.dto.InventoryRemoteDto;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryApiClient {

    private final RestClient inventoryRestClient;

    @CircuitBreaker(name = "inventory", fallbackMethod = "stockFallback")
    public Optional<Integer> getStock(String productId) {
        try {
            InventoryRemoteDto body =
                    inventoryRestClient
                            .get()
                            .uri("/api/v1/inventory/{id}", productId)
                            .retrieve()
                            .body(InventoryRemoteDto.class);
            if (body == null) {
                return Optional.empty();
            }
            return Optional.of(body.getStock());
        } catch (RestClientResponseException e) {
            if (e.getStatusCode().value() == 404) {
                return Optional.empty();
            }
            throw e;
        }
    }

    Optional<Integer> stockFallback(String productId, Throwable throwable) {
        log.warn("Inventory unavailable for {}: {}", productId, throwable.toString());
        return Optional.empty();
    }
}