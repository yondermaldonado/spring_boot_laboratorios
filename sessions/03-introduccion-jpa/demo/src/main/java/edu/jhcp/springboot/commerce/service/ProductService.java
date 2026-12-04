package edu.jhcp.springboot.commerce.service;

import edu.jhcp.springboot.commerce.entity.Product;
import edu.jhcp.springboot.commerce.repository.ProductRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.math.BigDecimal;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Retorna una lista porque varios productos
// pueden tener el mismo nombre.
    public List<Product> findProductsByName(String name) {
        return productRepository.findByNameOrderByIdAsc(name);
    }
    // Aplicamos lo aprendido en sesión 02: constructor único, sin @Autowired obligatorio.
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findProducts(Long categoryId) {
        if (categoryId == null) {
            return productRepository.findAll(Sort.by("id"));
        }
        return productRepository.findByCategory_IdOrderByIdAsc(categoryId);
    }

    public Optional<Product> findById(Long id) {
        // Optional vacío indica que no hay producto; no llamar get() sin comprobarlo.
        return productRepository.findById(id);
    }

    public List<Product> findAvailableProducts() {
        return productRepository.findAvailableProducts();
    }

    public List<Product> findProductsWithMaxPrice(BigDecimal maxPrice) {
        return productRepository.findProductsWithMaxPrice(maxPrice);
    }

    public List<Product> findProductsByCategoryName(String categoryName) {
        return productRepository.findProductsByCategoryName(categoryName);
    }
    public List<Product> findProductsInPriceRange(
            BigDecimal minPrice, BigDecimal maxPrice) {

        return productRepository.findProductsInPriceRange(
                minPrice, maxPrice);
    }
}
