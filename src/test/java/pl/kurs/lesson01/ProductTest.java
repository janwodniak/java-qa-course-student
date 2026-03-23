package pl.kurs.lesson01;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import pl.kurs.lesson01.model.Product;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lesson 1 — Product")
class ProductTest {

    private Product createTestProduct() {
        return new Product(1L, "Cycling Jersey", new BigDecimal("99.99"), "clothing", 10);
    }

    @Nested
    @DisplayName("decreaseStock()")
    class DecreaseStock {

        @Test
        @DisplayName("should decrease stock by the given amount")
        void shouldDecreaseStock() {
            Product product = createTestProduct();
            product.decreaseStock(3);
            assertEquals(7, product.getStockQuantity());
        }

        @Test
        @DisplayName("should allow decreasing to zero")
        void shouldDecreaseToZero() {
            Product product = createTestProduct();
            product.decreaseStock(10);
            assertEquals(0, product.getStockQuantity());
        }

        @Test
        @DisplayName("should throw when amount <= 0")
        void shouldThrowWhenAmountZeroOrNegative() {
            Product product = createTestProduct();
            assertThrows(IllegalArgumentException.class, () -> product.decreaseStock(0));
            assertThrows(IllegalArgumentException.class, () -> product.decreaseStock(-1));
        }

        @Test
        @DisplayName("should throw when amount > stockQuantity")
        void shouldThrowWhenAmountExceedsStock() {
            Product product = createTestProduct();
            assertThrows(IllegalArgumentException.class, () -> product.decreaseStock(11));
        }
    }

    @Nested
    @DisplayName("increaseStock()")
    class IncreaseStock {

        @Test
        @DisplayName("should increase stock by the given amount")
        void shouldIncreaseStock() {
            Product product = createTestProduct();
            product.increaseStock(5);
            assertEquals(15, product.getStockQuantity());
        }

        @Test
        @DisplayName("should throw when amount <= 0")
        void shouldThrowWhenAmountZeroOrNegative() {
            Product product = createTestProduct();
            assertThrows(IllegalArgumentException.class, () -> product.increaseStock(0));
            assertThrows(IllegalArgumentException.class, () -> product.increaseStock(-5));
        }
    }

    @Nested
    @DisplayName("isAvailable()")
    class IsAvailable {

        @Test
        @DisplayName("should return true when stock > 0")
        void shouldReturnTrueWhenInStock() {
            Product product = createTestProduct();
            assertTrue(product.isAvailable());
        }

        @Test
        @DisplayName("should return false when stock == 0")
        void shouldReturnFalseWhenOutOfStock() {
            Product product = new Product(2L, "Water Bottle", new BigDecimal("29.99"), "accessories", 0);
            assertFalse(product.isAvailable());
        }
    }

    @Nested
    @DisplayName("equals() and hashCode()")
    class EqualsAndHashCode {

        @Test
        @DisplayName("two products with the same ID should be equal")
        void shouldBeEqualWhenSameId() {
            Product p1 = new Product(1L, "Cycling Jersey", new BigDecimal("99.99"), "clothing", 10);
            Product p2 = new Product(1L, "Different Name", new BigDecimal("49.99"), "other", 5);
            assertEquals(p1, p2);
        }

        @Test
        @DisplayName("two products with different IDs should not be equal")
        void shouldNotBeEqualWhenDifferentId() {
            Product p1 = new Product(1L, "Cycling Jersey", new BigDecimal("99.99"), "clothing", 10);
            Product p2 = new Product(2L, "Cycling Jersey", new BigDecimal("99.99"), "clothing", 10);
            assertNotEquals(p1, p2);
        }

        @Test
        @DisplayName("hashCode should be the same for equal objects")
        void shouldHaveSameHashCodeWhenEqual() {
            Product p1 = new Product(1L, "A", new BigDecimal("10"), "x", 1);
            Product p2 = new Product(1L, "B", new BigDecimal("20"), "y", 2);
            assertEquals(p1.hashCode(), p2.hashCode());
        }

        @Test
        @DisplayName("Set should not allow duplicates (same ID)")
        void shouldNotAllowDuplicatesInSet() {
            Set<Product> set = new HashSet<>();
            set.add(new Product(1L, "A", new BigDecimal("10"), "x", 1));
            set.add(new Product(1L, "B", new BigDecimal("20"), "y", 2));
            assertEquals(1, set.size());
        }

        @Test
        @DisplayName("product should not be equal to null")
        void shouldNotBeEqualToNull() {
            Product product = createTestProduct();
            assertNotEquals(null, product);
        }
    }
}
