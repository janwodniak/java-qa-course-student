package pl.kurs.lesson01.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * LESSON 1 — Domain Model: Product
 *
 * Represents a product in a store.
 *
 * THEORY:
 * - A class is a "blueprint" for an object. Each Product has its own fields (id, name, price, category).
 * - equals() and hashCode() — needed so that collections (Set, Map) compare objects correctly.
 *   Without them, two Product objects with the same ID will be treated as different!
 * - BigDecimal instead of double — in finance, never use double (precision issues).
 *
 * YOUR TASK: Implement the methods marked with // TODO below.
 * Read the tests in ProductTest.java to understand expected behavior.
 */
public class Product {

    private final Long id;
    private final String name;
    private final BigDecimal price;
    private final String category;
    private int stockQuantity;

    public Product(Long id, String name, BigDecimal price, String category, int stockQuantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.stockQuantity = stockQuantity;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    /**
     * Decreases stock by the given amount.
     * Throws IllegalArgumentException if amount <= 0 or amount > stockQuantity.
     */
    public void decreaseStock(int amount) {
        // TODO: Implement this method
        // - If amount <= 0 → throw IllegalArgumentException
        // - If amount > stockQuantity → throw IllegalArgumentException
        // - Otherwise, decrease stockQuantity by amount
    }

    /**
     * Increases stock by the given amount.
     * Throws IllegalArgumentException if amount <= 0.
     */
    public void increaseStock(int amount) {
        // TODO: Implement this method
        // - If amount <= 0 → throw IllegalArgumentException
        // - Otherwise, increase stockQuantity by amount
    }

    /**
     * Returns true if the product is in stock (stockQuantity > 0).
     */
    public boolean isAvailable() {
        // TODO: Implement this method
        // - Return true if stockQuantity > 0
        return false;
    }

    /**
     * Two products are equal if they have the same id.
     */
    // TODO: Implement equals() and hashCode()
    // Two products are equal if they have the same id.
    // Hint: use Objects.equals(id, other.id) and Objects.hash(id)

    @Override
    public String toString() {
        return "Product{id=" + id + ", name='" + name + "', price=" + price +
                ", category='" + category + "', stock=" + stockQuantity + "}";
    }
}
