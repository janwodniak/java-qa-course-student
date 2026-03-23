package pl.kurs.lesson03;

import pl.kurs.lesson01.model.Product;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * LESSON 3 — Stream API: ProductSearchService
 *
 * Product search service — filtering, sorting, aggregation.
 *
 * THEORY:
 * Stream API is a powerful tool for processing collections:
 *
 * - filter(predicate)  — filters elements matching a condition
 * - map(function)       — transforms each element
 * - sorted(comparator)  — sorts
 * - collect(collector)  — collects result into a collection
 * - reduce()            — reduces to a single value
 * - findFirst()         — returns the first element (Optional)
 * - count()             — counts elements
 * - distinct()          — removes duplicates
 *
 * Collectors:
 * - toList()            — to a list
 * - toSet()             — to a set
 * - groupingBy()        — grouping
 * - joining()           — joining strings
 *
 * YOUR TASK: Implement all methods below using Stream API.
 * No for/while loops — use streams only!
 */
public class ProductSearchService {

    private final List<Product> products;

    public ProductSearchService(List<Product> products) {
        this.products = new ArrayList<>(products);
    }

    /**
     * Returns products in the given category.
     */
    public List<Product> findByCategory(String category) {
        // TODO: Filter products by category using Stream API
        return new ArrayList<>();
    }

    /**
     * Returns products whose price is in the range [minPrice, maxPrice] (inclusive).
     */
    public List<Product> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        // TODO: Filter products whose price is in [minPrice, maxPrice]
        // Hint: use compareTo() for BigDecimal comparison
        return new ArrayList<>();
    }

    /**
     * Returns products whose name contains the given text (case-insensitive).
     */
    public List<Product> searchByName(String query) {
        // TODO: Filter products whose name contains query (case-insensitive)
        return new ArrayList<>();
    }

    /**
     * Returns products sorted by price ascending.
     */
    public List<Product> sortByPriceAscending() {
        // TODO: Return products sorted by price ascending
        return new ArrayList<>();
    }

    /**
     * Returns products sorted by price descending.
     */
    public List<Product> sortByPriceDescending() {
        // TODO: Return products sorted by price descending
        return new ArrayList<>();
    }

    /**
     * Returns the most expensive product (Optional — because the list may be empty).
     */
    public Optional<Product> findMostExpensive() {
        // TODO: Return the most expensive product
        return Optional.empty();
    }

    /**
     * Returns the cheapest product.
     */
    public Optional<Product> findCheapest() {
        // TODO: Return the cheapest product
        return Optional.empty();
    }

    /**
     * Calculates the average price of all products.
     * If the list is empty — returns empty OptionalDouble.
     *
     * THEORY:
     * mapToDouble() converts an object stream to a DoubleStream,
     * which has methods like average(), sum(), max(), min().
     */
    public OptionalDouble averagePrice() {
        // TODO: Calculate average price
        // Hint: mapToDouble(p -> p.getPrice().doubleValue()).average()
        return OptionalDouble.empty();
    }

    /**
     * Groups products by category.
     * Returns Map<String, List<Product>> — key is the category.
     *
     * THEORY:
     * Collectors.groupingBy() automatically groups elements by the given key.
     */
    public Map<String, List<Product>> groupByCategory() {
        // TODO: Group products by category
        // Hint: Collectors.groupingBy(Product::getCategory)
        return new HashMap<>();
    }

    /**
     * Returns a list of unique categories (sorted alphabetically).
     */
    public List<String> getAllCategories() {
        // TODO: Return sorted list of unique categories
        return new ArrayList<>();
    }

    /**
     * Returns only available products (stockQuantity > 0).
     */
    public List<Product> findAvailable() {
        // TODO: Return only available products (stockQuantity > 0)
        return new ArrayList<>();
    }

    /**
     * Returns the total inventory value (sum of: price * stock quantity, for each product).
     */
    public BigDecimal calculateTotalInventoryValue() {
        // TODO: Calculate total value: sum of (price * stockQuantity) for each product
        return BigDecimal.ZERO;
    }
}
