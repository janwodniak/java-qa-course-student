package pl.kurs.lesson01;

import pl.kurs.lesson01.model.Product;

import java.util.*;
import java.util.stream.Collectors;

/**
 * LESSON 1 — Collections: ProductCatalog
 *
 * Product catalog — manages the list of products in a store.
 *
 * THEORY:
 * - List — ordered collection, allows duplicates
 * - Set — unordered collection, does NOT allow duplicates (that's why equals/hashCode is needed!)
 * - Map — key-value pairs, fast lookup by key
 *
 * In this exercise we use Map<Long, Product> — key is the product ID.
 * This makes lookup by ID O(1) — very fast.
 *
 * YOUR TASK: Implement the methods marked with // TODO below.
 * Read the tests in ProductCatalogTest.java to understand expected behavior.
 */
public class ProductCatalog {

    private final Map<Long, Product> products = new HashMap<>();

    /**
     * Adds a product to the catalog.
     * Throws IllegalArgumentException if product is null or if a product with the same ID already exists.
     */
    public void addProduct(Product product) {
        // TODO: Implement this method
        // - If product is null → throw IllegalArgumentException
        // - If product with same ID already exists → throw IllegalArgumentException
        // - Otherwise, add to map: products.put(product.getId(), product)
    }

    /**
     * Removes a product from the catalog by ID.
     * Throws IllegalArgumentException if no product with the given ID exists.
     */
    public void removeProduct(Long productId) {
        // TODO: Implement this method
        // - If product not found → throw IllegalArgumentException
        // - Otherwise, remove from map
    }

    /**
     * Returns a product by ID.
     * Returns Optional.empty() if not found.
     *
     * THEORY:
     * Optional is a safer alternative to null.
     * Instead of returning null (which may cause NullPointerException),
     * we return Optional.empty() — forcing the caller to handle the missing case.
     */
    public Optional<Product> findById(Long id) {
        // TODO: Implement this method
        // Return Optional.ofNullable(products.get(id))
        return Optional.empty();
    }

    /**
     * Returns a list of all products in the catalog.
     * The list is a NEW copy (so modifications to the list don't affect the catalog).
     */
    public List<Product> getAllProducts() {
        // TODO: Implement this method
        // Return a new list with all products from the map
        return new ArrayList<>();
    }

    /**
     * Returns a list of products in the given category.
     */
    public List<Product> getProductsByCategory(String category) {
        // TODO: Implement this method
        // Filter products by category, return as List
        return new ArrayList<>();
    }

    /**
     * Returns the number of products in the catalog.
     */
    public int size() {
        // TODO: Implement this method
        return 0;
    }

    /**
     * Returns true if the catalog is empty.
     */
    public boolean isEmpty() {
        // TODO: Implement this method
        return false;
    }
}
