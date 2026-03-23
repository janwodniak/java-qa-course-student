package pl.kurs.lesson05;

import pl.kurs.lesson01.model.Customer;
import pl.kurs.lesson02.DiscountStrategy;
import pl.kurs.lesson02.OrderStatus;
import pl.kurs.lesson04.OrderItem;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * LESSON 5 — Model: Order
 *
 * An order combining everything from previous lessons:
 * - Customer (lesson 1)
 * - OrderItem with Product (lesson 1, 4)
 * - OrderStatus enum (lesson 2)
 * - DiscountStrategy (lesson 2)
 *
 * This class is fully implemented — read it to understand the structure.
 */
public class Order {

    private static long idCounter = 0;

    private final Long id;
    private final Customer customer;
    private final List<OrderItem> items;
    private final LocalDateTime createdAt;
    private OrderStatus status;
    private DiscountStrategy discountStrategy;
    private BigDecimal totalPrice;

    public Order(Customer customer, List<OrderItem> items) {
        this.id = ++idCounter;
        this.customer = customer;
        this.items = new ArrayList<>(items);
        this.createdAt = LocalDateTime.now();
        this.status = OrderStatus.NEW;
        this.totalPrice = BigDecimal.ZERO;
    }

    public Long getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public DiscountStrategy getDiscountStrategy() {
        return discountStrategy;
    }

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    @Override
    public String toString() {
        return "Order{id=" + id + ", customer=" + customer.getFullName() +
                ", status=" + status + ", total=" + totalPrice +
                ", items=" + items.size() + "}";
    }
}
