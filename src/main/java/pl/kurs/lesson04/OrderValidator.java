package pl.kurs.lesson04;

import pl.kurs.lesson04.exception.InvalidOrderException;
import pl.kurs.lesson04.exception.ProductOutOfStockException;

import java.util.List;

/**
 * LESSON 4 — Validation: OrderValidator
 *
 * Validates an order before it is placed.
 *
 * THEORY:
 * Input validation is a CRITICAL part of every application.
 * Rules:
 * 1. Validate EARLY — at the entry point, not in the middle of logic
 * 2. Throw SPECIFIC exceptions describing what went wrong
 * 3. "Guard clauses" — check at the beginning of the method and throw immediately
 *
 * Guard clause pattern:
 * ```java
 * public void doSomething(String name) {
 *     if (name == null || name.isBlank()) {
 *         throw new IllegalArgumentException("Name cannot be empty");
 *     }
 *     // here we know name is valid
 * }
 * ```
 *
 * YOUR TASK: Implement the validate() method below using guard clauses.
 * Read the tests in OrderValidatorTest.java to understand expected behavior.
 */
public class OrderValidator {

    private static final int MAX_ITEMS_PER_ORDER = 10;
    private static final int MAX_QUANTITY_PER_ITEM = 99;

    /**
     * Validates an order. Throws an exception if the order is invalid.
     *
     * Rules:
     * 1. Items list cannot be null or empty → InvalidOrderException("items", "...")
     * 2. Number of items cannot exceed MAX_ITEMS_PER_ORDER → InvalidOrderException("items", "...")
     * 3. Each item must have quantity > 0 and <= MAX_QUANTITY_PER_ITEM → InvalidOrderException("quantity", "...")
     * 4. Each item must have product != null → InvalidOrderException("product", "...")
     * 5. Each product must have sufficient stock → ProductOutOfStockException(productId, productName)
     * 6. customerEmail cannot be null, empty, or missing '@' → InvalidOrderException("email", "...")
     */
    public void validate(List<OrderItem> items, String customerEmail) {
        // TODO: Implement validation using guard clauses
        //
        // 1. items == null || items.isEmpty() → throw InvalidOrderException("items", "...")
        // 2. items.size() > MAX_ITEMS_PER_ORDER → throw InvalidOrderException("items", "...")
        // 3. For each item:
        //    - item.getProduct() == null → throw InvalidOrderException("product", "...")
        //    - item.getQuantity() <= 0 || > MAX_QUANTITY_PER_ITEM → throw InvalidOrderException("quantity", "...")
        //    - product stock < quantity → throw ProductOutOfStockException(id, name)
        // 4. Email: null, blank, or missing '@' → throw InvalidOrderException("email", "...")
    }
}
