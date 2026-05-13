package com.ecommerce.product.entity;

@Document("products")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    private String id;
 private String nombre;
     private String descripcion;
     private BigDecimal price;
     private boolean active;
}
