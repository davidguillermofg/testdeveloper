package com.ecommerce.product.repository;

import com.ecommerce.product.entity.Product;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product, String> {

    List<Product> findByActiveTrueAndNameContainingIgnoreCase(String namePart);
    List<Product> findByActiveTrueAndDescriptionContainingIgnoreCase(String descriptionPart);
}