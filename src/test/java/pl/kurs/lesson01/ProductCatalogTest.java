package pl.kurs.lesson01;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import pl.kurs.lesson01.model.Product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lesson 1 — ProductCatalog")
class ProductCatalogTest {

    private ProductCatalog catalog;
    private Product jersey;
    private Product shorts;
    private Product bottle;

    @BeforeEach
    void setUp() {
        catalog = new ProductCatalog();
        jersey = new Product(1L, "Cycling Jersey", new BigDecimal("149.99"), "clothing", 20);
        shorts = new Product(2L, "Padded Shorts", new BigDecimal("199.99"), "clothing", 15);
        bottle = new Product(3L, "Water Bottle 750ml", new BigDecimal("39.99"), "accessories", 50);
    }

    @Nested
    @DisplayName("addProduct()")
    class AddProduct {

        @Test
        @DisplayName("should add a product to the catalog")
        void shouldAddProduct() {
            catalog.addProduct(jersey);
            assertEquals(1, catalog.size());
            assertFalse(catalog.isEmpty());
        }

        @Test
        @DisplayName("should add multiple products")
        void shouldAddMultipleProducts() {
            catalog.addProduct(jersey);
            catalog.addProduct(shorts);
            catalog.addProduct(bottle);
            assertEquals(3, catalog.size());
        }

        @Test
        @DisplayName("should throw when duplicate ID")
        void shouldThrowWhenDuplicateId() {
            catalog.addProduct(jersey);
            Product duplicate = new Product(1L, "Other Product", new BigDecimal("10"), "other", 1);
            assertThrows(IllegalArgumentException.class, () -> catalog.addProduct(duplicate));
        }

        @Test
        @DisplayName("should throw when product is null")
        void shouldThrowWhenNull() {
            assertThrows(IllegalArgumentException.class, () -> catalog.addProduct(null));
        }
    }

    @Nested
    @DisplayName("removeProduct()")
    class RemoveProduct {

        @Test
        @DisplayName("should remove an existing product")
        void shouldRemoveExistingProduct() {
            catalog.addProduct(jersey);
            catalog.addProduct(shorts);
            catalog.removeProduct(1L);
            assertEquals(1, catalog.size());
            assertTrue(catalog.findById(1L).isEmpty());
        }

        @Test
        @DisplayName("should throw when product not found")
        void shouldThrowWhenProductNotFound() {
            assertThrows(IllegalArgumentException.class, () -> catalog.removeProduct(999L));
        }
    }

    @Nested
    @DisplayName("findById()")
    class FindById {

        @Test
        @DisplayName("should find an existing product")
        void shouldFindExistingProduct() {
            catalog.addProduct(jersey);
            Optional<Product> found = catalog.findById(1L);
            assertTrue(found.isPresent());
            assertEquals("Cycling Jersey", found.get().getName());
        }

        @Test
        @DisplayName("should return empty for non-existing ID")
        void shouldReturnEmptyForNonExistingId() {
            Optional<Product> found = catalog.findById(999L);
            assertTrue(found.isEmpty());
        }
    }

    @Nested
    @DisplayName("getProductsByCategory()")
    class GetByCategory {

        @Test
        @DisplayName("should return products in the given category")
        void shouldReturnProductsInCategory() {
            catalog.addProduct(jersey);
            catalog.addProduct(shorts);
            catalog.addProduct(bottle);

            List<Product> clothing = catalog.getProductsByCategory("clothing");
            assertEquals(2, clothing.size());
        }

        @Test
        @DisplayName("should return empty list when no products match category")
        void shouldReturnEmptyListWhenNoCategoryMatch() {
            catalog.addProduct(jersey);
            List<Product> result = catalog.getProductsByCategory("electronics");
            assertTrue(result.isEmpty());
        }
    }

    @Nested
    @DisplayName("isEmpty() and size()")
    class IsEmptyAndSize {

        @Test
        @DisplayName("new catalog should be empty")
        void shouldBeEmptyWhenNew() {
            assertTrue(catalog.isEmpty());
            assertEquals(0, catalog.size());
        }

        @Test
        @DisplayName("catalog should not be empty after adding a product")
        void shouldNotBeEmptyAfterAdd() {
            catalog.addProduct(jersey);
            assertFalse(catalog.isEmpty());
        }
    }
}
