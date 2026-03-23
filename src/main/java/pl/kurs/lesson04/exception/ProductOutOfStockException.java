package pl.kurs.lesson04.exception;

/**
 * LESSON 4 — Custom Exception: ProductOutOfStockException
 *
 * Thrown when a product is unavailable (out of stock).
 * Stores the product ID for easy problem identification.
 *
 * EXAMPLE IMPLEMENTATION (reference solution):
 * This exception is fully implemented.
 */
public class ProductOutOfStockException extends RuntimeException {

    private final Long productId;

    public ProductOutOfStockException(Long productId) {
        super("Product with ID " + productId + " is out of stock");
        this.productId = productId;
    }

    public ProductOutOfStockException(Long productId, String productName) {
        super("Product '" + productName + "' (ID: " + productId + ") is out of stock");
        this.productId = productId;
    }

    public Long getProductId() {
        return productId;
    }
}
