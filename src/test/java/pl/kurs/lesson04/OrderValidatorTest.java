package pl.kurs.lesson04;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import pl.kurs.lesson01.model.Product;
import pl.kurs.lesson04.exception.InvalidOrderException;
import pl.kurs.lesson04.exception.ProductOutOfStockException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lesson 4 — OrderValidator")
class OrderValidatorTest {

    private OrderValidator validator;
    private Product jersey;
    private Product bottle;

    @BeforeEach
    void setUp() {
        validator = new OrderValidator();
        jersey = new Product(1L, "Cycling Jersey", new BigDecimal("99.99"), "clothing", 10);
        bottle = new Product(2L, "Water Bottle", new BigDecimal("29.99"), "accessories", 5);
    }

    private List<OrderItem> validItems() {
        return List.of(new OrderItem(jersey, 2), new OrderItem(bottle, 1));
    }

    @Nested
    @DisplayName("Happy path")
    class HappyPath {

        @Test
        @DisplayName("valid order should not throw an exception")
        void shouldPassForValidOrder() {
            assertDoesNotThrow(() -> validator.validate(validItems(), "anna@test.com"));
        }
    }

    @Nested
    @DisplayName("Items list validation")
    class ItemsValidation {

        @Test
        @DisplayName("null items → InvalidOrderException")
        void shouldThrowWhenItemsNull() {
            InvalidOrderException ex = assertThrows(InvalidOrderException.class,
                    () -> validator.validate(null, "anna@test.com"));
            assertEquals("items", ex.getField());
        }

        @Test
        @DisplayName("empty list → InvalidOrderException")
        void shouldThrowWhenItemsEmpty() {
            InvalidOrderException ex = assertThrows(InvalidOrderException.class,
                    () -> validator.validate(Collections.emptyList(), "anna@test.com"));
            assertEquals("items", ex.getField());
        }

        @Test
        @DisplayName("more than 10 items → InvalidOrderException")
        void shouldThrowWhenTooManyItems() {
            List<OrderItem> tooMany = new ArrayList<>();
            for (int i = 0; i < 11; i++) {
                tooMany.add(new OrderItem(
                        new Product((long) i, "Prod" + i, BigDecimal.TEN, "cat", 100), 1));
            }
            InvalidOrderException ex = assertThrows(InvalidOrderException.class,
                    () -> validator.validate(tooMany, "anna@test.com"));
            assertEquals("items", ex.getField());
        }
    }

    @Nested
    @DisplayName("Item validation")
    class ItemValidation {

        @Test
        @DisplayName("quantity = 0 → InvalidOrderException")
        void shouldThrowWhenQuantityZero() {
            List<OrderItem> items = List.of(new OrderItem(jersey, 0));
            InvalidOrderException ex = assertThrows(InvalidOrderException.class,
                    () -> validator.validate(items, "anna@test.com"));
            assertEquals("quantity", ex.getField());
        }

        @Test
        @DisplayName("negative quantity → InvalidOrderException")
        void shouldThrowWhenQuantityNegative() {
            List<OrderItem> items = List.of(new OrderItem(jersey, -1));
            InvalidOrderException ex = assertThrows(InvalidOrderException.class,
                    () -> validator.validate(items, "anna@test.com"));
            assertEquals("quantity", ex.getField());
        }

        @Test
        @DisplayName("quantity > 99 → InvalidOrderException")
        void shouldThrowWhenQuantityTooHigh() {
            List<OrderItem> items = List.of(new OrderItem(jersey, 100));
            InvalidOrderException ex = assertThrows(InvalidOrderException.class,
                    () -> validator.validate(items, "anna@test.com"));
            assertEquals("quantity", ex.getField());
        }

        @Test
        @DisplayName("product = null → InvalidOrderException")
        void shouldThrowWhenProductNull() {
            List<OrderItem> items = List.of(new OrderItem(null, 1));
            InvalidOrderException ex = assertThrows(InvalidOrderException.class,
                    () -> validator.validate(items, "anna@test.com"));
            assertEquals("product", ex.getField());
        }
    }

    @Nested
    @DisplayName("Stock validation")
    class StockValidation {

        @Test
        @DisplayName("ordering more than in stock → ProductOutOfStockException")
        void shouldThrowWhenNotEnoughStock() {
            // bottle has stock=5, ordering 10
            List<OrderItem> items = List.of(new OrderItem(bottle, 10));
            ProductOutOfStockException ex = assertThrows(ProductOutOfStockException.class,
                    () -> validator.validate(items, "anna@test.com"));
            assertEquals(2L, ex.getProductId());
        }

        @Test
        @DisplayName("ordering exactly the available stock — should pass")
        void shouldPassWhenExactStock() {
            List<OrderItem> items = List.of(new OrderItem(bottle, 5));
            assertDoesNotThrow(() -> validator.validate(items, "anna@test.com"));
        }
    }

    @Nested
    @DisplayName("Email validation")
    class EmailValidation {

        @Test
        @DisplayName("null email → InvalidOrderException")
        void shouldThrowWhenEmailNull() {
            InvalidOrderException ex = assertThrows(InvalidOrderException.class,
                    () -> validator.validate(validItems(), null));
            assertEquals("email", ex.getField());
        }

        @Test
        @DisplayName("empty email → InvalidOrderException")
        void shouldThrowWhenEmailEmpty() {
            InvalidOrderException ex = assertThrows(InvalidOrderException.class,
                    () -> validator.validate(validItems(), ""));
            assertEquals("email", ex.getField());
        }

        @Test
        @DisplayName("email without @ → InvalidOrderException")
        void shouldThrowWhenEmailInvalid() {
            InvalidOrderException ex = assertThrows(InvalidOrderException.class,
                    () -> validator.validate(validItems(), "anna.test.com"));
            assertEquals("email", ex.getField());
        }
    }
}
