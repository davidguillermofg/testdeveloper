package com.ecommerce.product.mapper;

import com.ecommerce.product.dto.LegacyProductInput;
import com.ecommerce.product.entity.Product;
import java.math.BigDecimal;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "name", source = "title")
    @Mapping(target = "price", source = "price", qualifiedByName = "stringToBigDecimal")
    Product toProduct(LegacyProductInput input);

    @Named("stringToBigDecimal")
    default BigDecimal stringToBigDecimal(String raw) {
        if (raw == null || raw.isBlank()) {
            return null;
        }
        return new BigDecimal(raw.trim());
    }
}