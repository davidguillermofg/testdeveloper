package com.ecommerce.product.service;

import com.ecommerce.product.dto.LegacyProductInput;
import com.ecommerce.product.mapper.ProductMapper;
import com.ecommerce.product.repository.ProductRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

@Component
@Profile("!test")
@RequiredArgsConstructor
@Slf4j
public class CatalogSeedService implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final ObjectMapper objectMapper;

    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() > 0) {
            log.info("Catalog already seeded ({} products)", productRepository.count());
            return;
        }
        ClassPathResource resource = new ClassPathResource("data/products-input.json");
        try (InputStream in = resource.getInputStream()) {
            List<LegacyProductInput> rows = objectMapper.readValue(in, new TypeReference<>() {});
            for (LegacyProductInput row : rows) {
                productRepository.save(productMapper.toProduct(row));
            }
            log.info("Seeded {} products from JSON", rows.size());
        }
    }
}