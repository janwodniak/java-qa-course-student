package pl.kurs.lesson06;

import pl.kurs.lesson01.model.Product;

import java.math.BigDecimal;
import java.util.*;

/**
 * LESSON 6 — Testing: ShoppingCart
 *
 * Shopping cart — this lesson is the REVERSE of previous ones.
 * This time your task is:
 *
 * 1. FIRST read the tests (ShoppingCartTest.java)
 * 2. THEN implement the methods in this class so the tests pass
 *
 * THEORY:
 * Test-Driven Development (TDD) — writing tests BEFORE implementation.
 * In QA work you will write tests for existing code,
 * but understanding TDD helps write better tests.
 *
 * TDD cycle:
 * 1. RED — write a test that fails
 * 2. GREEN — write minimal implementation to make the test pass
 * 3. REFACTOR — improve the code, tests should still pass
 *
 * YOUR TASK: Implement all methods below.
 * Read EVERY test in ShoppingCartTest.java to understand expected behavior.
 * There are NO hints beyond the tests!
 */
public class ShoppingCart {

    private static final int MAX_QUANTITY_PER_PRODUCT = 10;

    // Map: Product -> quantity in the cart
    private final Map<Product, Integer> items = new LinkedHashMap<>();

    /**
     * Adds a product to the cart.
     * If the product is already in the cart — increases the quantity.
     * If the total quantity exceeds MAX_QUANTITY_PER_PRODUCT — throws IllegalArgumentException.
     * If product is null — throws IllegalArgumentException.
     * If quantity <= 0 — throws IllegalArgumentException.
     */
    public void addProduct(Product product, int quantity) {
        // TODO: Implement this method
        // Read the tests to discover the rules!
    }

    /**
     * Adds 1 unit of the product to the cart.
     */
    public void addProduct(Product product) {
        // TODO: Implement this method (hint: delegate to addProduct(product, 1))
    }

    /**
     * Removes a product from the cart entirely.
     * If the product is not in the cart — throws IllegalArgumentException.
     */
    public void removeProduct(Product product) {
        // TODO: Implement this method
    }

    /**
     * Decreases the quantity of a product in the cart by the given amount.
     * If the quantity after decrease is <= 0 — removes the product from the cart.
     * If the product is not in the cart — throws IllegalArgumentException.
     */
    public void decreaseQuantity(Product product, int amount) {
        // TODO: Implement this method
    }

    /**
     * Returns the quantity of the given product in the cart.
     * If the product is not in the cart — returns 0.
     */
    public int getQuantity(Product product) {
        // TODO: Implement this method
        return 0;
    }

    /**
     * Checks if the product is in the cart.
     */
    public boolean containsProduct(Product product) {
        // TODO: Implement this method
        return false;
    }

    /**
     * Returns the total number of items (sum of all quantities).
     */
    public int getTotalItemCount() {
        // TODO: Implement this method
        return 0;
    }

    /**
     * Returns the number of unique products in the cart.
     */
    public int getUniqueProductCount() {
        // TODO: Implement this method
        return 0;
    }

    /**
     * Calculates the total price of the cart (price * quantity, for each product).
     */
    public BigDecimal getTotalPrice() {
        // TODO: Implement this method
        return BigDecimal.ZERO;
    }

    /**
     * Clears the cart (removes all products).
     */
    public void clear() {
        // TODO: Implement this method
    }

    /**
     * Checks if the cart is empty.
     */
    public boolean isEmpty() {
        // TODO: Implement this method
        return false;
    }

    /**
     * Returns an unmodifiable map of products in the cart.
     */
    public Map<Product, Integer> getItems() {
        // TODO: Implement this method (return unmodifiable map)
        return Collections.unmodifiableMap(items);
    }

    /**
     * Returns the most expensive product in the cart (Optional).
     */
    public Optional<Product> getMostExpensiveProduct() {
        // TODO: Implement this method
        return Optional.empty();
    }
}
