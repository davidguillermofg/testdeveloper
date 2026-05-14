Entrega de la prueba técnica e-commerce: dos Spring Boot en backend/inventory (stock, 8082) y backend/product (catalogo + Mongo, 8081).
Con Docker instalado, en la raiz del repo basta docker compose up --build y se levantan Mongo, inventario y catalogo juntos.
Para probar: http://localhost:8081/api/v1/products/search?query=iphone y la documentacion en http://localhost:8081/swagger-ui/index.html
Si el inventario falla, la busqueda sigue respondiendo con stock en null y el estado de inventario marcado como no disponible.