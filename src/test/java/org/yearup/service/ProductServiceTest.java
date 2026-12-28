package org.yearup.service;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
@Sql(scripts = "classpath:test-insert-data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class ProductServiceTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void search_withNoFilters_includesProductsThatAreNotFeatured() {

        ProductService service = new ProductService(productRepository);
        Product product = productRepository.findAll().get(0);
        product.setFeatured(false);
        productRepository.save(product);

        List<Product> results = service.search(null, null, null, null);

        assertTrue(results.stream().anyMatch(p -> p.getProductId() == product.getProductId()));
    }

    @Test
    void update_savesTheNewStock() {

        ProductService service = new ProductService(productRepository);
        Product existing = productRepository.findAll().get(0);
        int newStock = existing.getStock() + 50;

        Product changes = new Product();
        changes.setName(existing.getName());
        changes.setPrice(existing.getPrice());
        changes.setCategoryId(existing.getCategoryId());
        changes.setDescription(existing.getDescription());
        changes.setSubCategory(existing.getSubCategory());
        changes.setFeatured(existing.isFeatured());
        changes.setImageUrl(existing.getImageUrl());
        changes.setStock(newStock);

        service.update(existing.getProductId(), changes);

        assertEquals(newStock, productRepository.findById(existing.getProductId()).orElseThrow().getStock());
    }
}
