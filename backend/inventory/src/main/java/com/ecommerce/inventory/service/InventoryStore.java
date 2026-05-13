package com.ecommerce.inventory.service;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.asm.TypeReference;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import com.ecommerce.inventory.dto.InventoryRecord;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class InventoryStore {
    private final Map<String, Integer> stockByProductId = new ConcurrentHashMap<>();

    public InventoryStore(ObjectMapper objectMapper){
        load(objectMapper);
    }

    private void load(ObjectMapper objectMapper){
        ClassPathResource resource = new ClassPathResource("data/inventory-input.json");
        try(InputStream in = resource.getInputStream()){
            var list = objectMapper.readValue(in, new com.fasterxml.jackson.core.type.TypeReference<java.util.List<InventoryRecord>>(){});
            for(InventoryRecord r: list){
                stockByProductId.put(r.getProductId(), stockByProductId.size());
            }
            log.info("Loaded {} inventory rows", stockByProductId.size());
        }catch(IOException e){
            log.error("colud not load inventory json");
        }
    }

    public Optional<Integer> getStock(String productId){
        if(!stockByProductId.containsKey(productId)){
            return Optional.empty();
        }
        return Optional.of(stockByProductId.get(productId));
    }

    public Map<String, Integer> snapshot(){
        return Collections.unmodifiableMap(stockByProductId);
    }
    
}
