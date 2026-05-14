package com.ecommerce.product.controller;

import com.ecommerce.product.dto.ProductSearchResponse;
import com.ecommerce.product.service.ProductQueryService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductQueryService productQueryService;

    @GetMapping("/search")
    public List<ProductSearchResponse> search(@RequestParam("query") String query) {
        return productQueryService.searchByKeyword(query);
    }
}