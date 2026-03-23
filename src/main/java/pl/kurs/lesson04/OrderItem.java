package pl.kurs.lesson04;

import pl.kurs.lesson01.model.Product;

/**
 * LESSON 4 — Model: OrderItem
 *
 * An order line item — product + quantity.
 * This class is fully implemented.
 */
public class OrderItem {

    private final Product product;
    private final int quantity;

    public OrderItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return "OrderItem{product=" + product.getName() + ", qty=" + quantity + "}";
    }
}
