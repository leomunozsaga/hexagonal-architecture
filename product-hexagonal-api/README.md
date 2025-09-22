# Product Hexagonal API (Spring Boot + H2)

Estructura por paquetes (Dominio/Aplicación/Adapters) y CRUD REST de `Product` con H2.

## Paquetes
- `domain.models` → Modelo de dominio `Product` (puro)
- `domain.ports` → Contrato `ProductRepositoryPort`
- `application.services` → `ProductService` (usa el puerto)
- `adapters.inbound` → `ProductController` (API REST)
- `adapters.outbound.persistence` → JPA: `ProductEntity`, `ProductJpaRepository`, `ProductRepositoryAdapter`

## Correr
```bash
mvn spring-boot:run
```
- API: `http://localhost:8080/api/v1/products`
- H2 Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:productsdb`)

OpenAPI UI: `http://localhost:8080/swagger-ui/index.html`
