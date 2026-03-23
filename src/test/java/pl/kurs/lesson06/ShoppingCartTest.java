package pl.kurs.lesson06;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pl.kurs.lesson01.model.Product;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * LESSON 6 — Deep Dive: Testing with JUnit 5
 *
 * THEORY:
 *
 * Basic annotations:
 * - @Test              — marks a test method
 * - @BeforeEach        — executed BEFORE each test (setup)
 * - @AfterEach         — executed AFTER each test (cleanup)
 * - @BeforeAll         — once before ALL tests (static!)
 * - @AfterAll          — once after ALL tests (static!)
 * - @DisplayName       — readable test name in reports
 * - @Nested            — grouping tests into inner classes
 * - @Disabled          — disabling a test
 *
 * Advanced:
 * - @ParameterizedTest — test with multiple data sets
 * - @ValueSource       — data source for @ParameterizedTest
 * - @RepeatedTest      — repeating a test N times
 *
 * JUnit 5 Assertions:
 * - assertEquals(expected, actual)
 * - assertTrue / assertFalse
 * - assertThrows(ExceptionClass, () -> ...)
 * - assertDoesNotThrow(() -> ...)
 * - assertAll("group", () -> ..., () -> ...) — checks ALL, does not stop at first failure
 * - assertTimeout(Duration, () -> ...)
 *
 * AssertJ (fluent API — more readable):
 * - assertThat(actual).isEqualTo(expected)
 * - assertThat(list).hasSize(3).contains(element)
 * - assertThat(string).startsWith("abc").contains("bc")
 * - assertThatThrownBy(() -> ...).isInstanceOf(Exception.class).hasMessageContaining("error")
 */
@DisplayName("Lesson 6 — ShoppingCart (JUnit 5 Deep Dive)")
class ShoppingCartTest {

    private ShoppingCart cart;
    private Product jersey;
    private Product bottle;
    private Product helmet;

    // Executed once before all tests
    @BeforeAll
    static void beforeAll() {
        System.out.println("=== Starting ShoppingCart tests ===");
    }

    // Executed once after all tests
    @AfterAll
    static void afterAll() {
        System.out.println("=== ShoppingCart tests completed ===");
    }

    // Executed BEFORE EACH test — fresh cart and products
    @BeforeEach
    void setUp() {
        cart = new ShoppingCart();
        jersey = new Product(1L, "Cycling Jersey", new BigDecimal("149.99"), "clothing", 10);
        bottle = new Product(2L, "Water Bottle 750ml", new BigDecimal("39.99"), "accessories", 50);
        helmet = new Product(3L, "Aero Helmet", new BigDecimal("399.99"), "accessories", 5);
    }

    // ─── BASIC TESTS ───────────────────────────────────────────────

    @Nested
    @DisplayName("Basic operations")
    class BasicOperations {

        @Test
        @DisplayName("new cart should be empty")
        void newCartShouldBeEmpty() {
            assertTrue(cart.isEmpty());
            assertEquals(0, cart.getTotalItemCount());
            assertEquals(0, cart.getUniqueProductCount());
        }

        @Test
        @DisplayName("adding a product — cart is not empty")
        void shouldNotBeEmptyAfterAddingProduct() {
            cart.addProduct(jersey);

            assertFalse(cart.isEmpty());
            assertEquals(1, cart.getTotalItemCount());
            assertTrue(cart.containsProduct(jersey));
        }

        @Test
        @DisplayName("adding multiple units of the same product")
        void shouldAddMultipleQuantity() {
            cart.addProduct(jersey, 3);

            assertEquals(3, cart.getQuantity(jersey));
            assertEquals(3, cart.getTotalItemCount());
            assertEquals(1, cart.getUniqueProductCount());
        }

        @Test
        @DisplayName("adding the same product twice increases quantity")
        void shouldIncreaseQuantityWhenAddingSameProduct() {
            cart.addProduct(jersey, 2);
            cart.addProduct(jersey, 3);

            assertEquals(5, cart.getQuantity(jersey));
        }

        @Test
        @DisplayName("adding different products")
        void shouldTrackDifferentProducts() {
            cart.addProduct(jersey, 2);
            cart.addProduct(bottle, 1);
            cart.addProduct(helmet, 1);

            assertEquals(4, cart.getTotalItemCount());
            assertEquals(3, cart.getUniqueProductCount());
        }
    }

    // ─── REMOVAL ────────────────────────────────────────────────────

    @Nested
    @DisplayName("Removing products")
    class RemoveOperations {

        @Test
        @DisplayName("removing a product from the cart")
        void shouldRemoveProduct() {
            cart.addProduct(jersey, 3);
            cart.removeProduct(jersey);

            assertFalse(cart.containsProduct(jersey));
            assertEquals(0, cart.getQuantity(jersey));
        }

        @Test
        @DisplayName("decreasing quantity — product remains")
        void shouldDecreaseQuantity() {
            cart.addProduct(jersey, 5);
            cart.decreaseQuantity(jersey, 2);

            assertEquals(3, cart.getQuantity(jersey));
            assertTrue(cart.containsProduct(jersey));
        }

        @Test
        @DisplayName("decreasing quantity to 0 — automatic removal")
        void shouldRemoveWhenDecreasedToZero() {
            cart.addProduct(jersey, 3);
            cart.decreaseQuantity(jersey, 3);

            assertFalse(cart.containsProduct(jersey));
            assertTrue(cart.isEmpty());
        }

        @Test
        @DisplayName("decreasing quantity below 0 — automatic removal")
        void shouldRemoveWhenDecreasedBelowZero() {
            cart.addProduct(jersey, 2);
            cart.decreaseQuantity(jersey, 5);

            assertFalse(cart.containsProduct(jersey));
        }

        @Test
        @DisplayName("clear() empties the entire cart")
        void shouldClearCart() {
            cart.addProduct(jersey, 2);
            cart.addProduct(bottle, 1);
            cart.clear();

            assertTrue(cart.isEmpty());
            assertEquals(BigDecimal.ZERO, cart.getTotalPrice());
        }
    }

    // ─── PRICES ─────────────────────────────────────────────────────

    @Nested
    @DisplayName("Price calculations")
    class PriceCalculations {

        @Test
        @DisplayName("single product price × quantity")
        void shouldCalculateSingleProductTotal() {
            cart.addProduct(jersey, 2); // 2 × 149.99 = 299.98

            assertEquals(new BigDecimal("299.98"), cart.getTotalPrice());
        }

        @Test
        @DisplayName("total price of multiple products")
        void shouldCalculateMultiProductTotal() {
            cart.addProduct(jersey, 1);  // 149.99
            cart.addProduct(bottle, 2);   // 2 × 39.99 = 79.98

            assertEquals(new BigDecimal("229.97"), cart.getTotalPrice());
        }

        @Test
        @DisplayName("empty cart — price is 0")
        void emptyCartShouldHaveZeroPrice() {
            assertEquals(BigDecimal.ZERO, cart.getTotalPrice());
        }

        @Test
        @DisplayName("most expensive product in the cart")
        void shouldFindMostExpensiveProduct() {
            cart.addProduct(jersey);
            cart.addProduct(bottle);
            cart.addProduct(helmet);

            assertThat(cart.getMostExpensiveProduct())
                    .isPresent()
                    .hasValue(helmet);
        }

        @Test
        @DisplayName("empty cart — no most expensive product")
        void emptyCartShouldHaveNoMostExpensive() {
            assertThat(cart.getMostExpensiveProduct()).isEmpty();
        }
    }

    // ─── VALIDATION (EDGE CASES) ────────────────────────────────────

    @Nested
    @DisplayName("Validation and edge cases")
    class ValidationAndEdgeCases {

        @Test
        @DisplayName("null product → IllegalArgumentException")
        void shouldThrowForNullProduct() {
            assertThrows(IllegalArgumentException.class, () -> cart.addProduct(null));
        }

        // @ParameterizedTest — runs the test multiple times with different data
        @ParameterizedTest(name = "quantity={0} → IllegalArgumentException")
        @ValueSource(ints = {0, -1, -100})
        @DisplayName("invalid quantity → IllegalArgumentException")
        void shouldThrowForInvalidQuantity(int quantity) {
            assertThrows(IllegalArgumentException.class,
                    () -> cart.addProduct(jersey, quantity));
        }

        @Test
        @DisplayName("exceeding max quantity per product (10) → IllegalArgumentException")
        void shouldThrowWhenExceedingMaxQuantity() {
            cart.addProduct(jersey, 8);
            // Attempt to add 5 — total would be 13, max is 10
            assertThrows(IllegalArgumentException.class,
                    () -> cart.addProduct(jersey, 5));
        }

        @Test
        @DisplayName("exactly max quantity (10) — should pass")
        void shouldAllowExactMaxQuantity() {
            assertDoesNotThrow(() -> cart.addProduct(jersey, 10));
            assertEquals(10, cart.getQuantity(jersey));
        }

        @Test
        @DisplayName("removing non-existing product → IllegalArgumentException")
        void shouldThrowWhenRemovingNonExistingProduct() {
            assertThrows(IllegalArgumentException.class, () -> cart.removeProduct(jersey));
        }

        @Test
        @DisplayName("decreasing non-existing product → IllegalArgumentException")
        void shouldThrowWhenDecreasingNonExistingProduct() {
            assertThrows(IllegalArgumentException.class,
                    () -> cart.decreaseQuantity(jersey, 1));
        }

        @Test
        @DisplayName("getQuantity for product not in cart returns 0")
        void shouldReturnZeroForNonExistingProduct() {
            assertEquals(0, cart.getQuantity(jersey));
        }
    }

    // ─── assertAll — CHECKING MULTIPLE CONDITIONS AT ONCE ───────────

    @Nested
    @DisplayName("assertAll — grouped assertions")
    class GroupedAssertions {

        @Test
        @DisplayName("verifying cart state after complex operations")
        void shouldVerifyCartStateAfterComplexOperations() {
            cart.addProduct(jersey, 3);
            cart.addProduct(bottle, 2);
            cart.addProduct(helmet, 1);
            cart.decreaseQuantity(jersey, 1);

            // assertAll checks ALL conditions — even if the first one fails,
            // you see ALL errors at once (not just the first)
            assertAll("cart state after operations",
                    () -> assertEquals(2, cart.getQuantity(jersey), "jersey count"),
                    () -> assertEquals(2, cart.getQuantity(bottle), "bottle count"),
                    () -> assertEquals(1, cart.getQuantity(helmet), "helmet count"),
                    () -> assertEquals(5, cart.getTotalItemCount(), "total count"),
                    () -> assertEquals(3, cart.getUniqueProductCount(), "unique products"),
                    () -> assertFalse(cart.isEmpty(), "cart is not empty")
            );
        }
    }

    // ─── AssertJ — MORE READABLE ASSERTIONS ─────────────────────────

    @Nested
    @DisplayName("AssertJ — fluent assertions")
    class AssertJExamples {

        @Test
        @DisplayName("AssertJ: verifying collection")
        void shouldVerifyCartContents() {
            cart.addProduct(jersey, 2);
            cart.addProduct(bottle, 1);

            // AssertJ — chained, readable assertions
            assertThat(cart.getItems())
                    .hasSize(2)
                    .containsKey(jersey)
                    .containsKey(bottle);

            assertThat(cart.getTotalItemCount()).isEqualTo(3);
            assertThat(cart.isEmpty()).isFalse();
        }

        @Test
        @DisplayName("AssertJ: verifying exception")
        void shouldVerifyExceptionWithAssertJ() {
            // AssertJ — readable exception assertion
            assertThatThrownBy(() -> cart.addProduct(null))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("AssertJ: verifying BigDecimal")
        void shouldVerifyPriceWithAssertJ() {
            cart.addProduct(jersey, 1);
            cart.addProduct(bottle, 1);

            // 149.99 + 39.99 = 189.98
            assertThat(cart.getTotalPrice())
                    .isEqualByComparingTo(new BigDecimal("189.98"));
        }
    }
}
