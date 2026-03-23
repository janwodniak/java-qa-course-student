package pl.kurs.lesson05;

import pl.kurs.lesson01.model.Customer;
import pl.kurs.lesson02.DiscountStrategy;
import pl.kurs.lesson02.NoDiscount;
import pl.kurs.lesson02.OrderStatus;
import pl.kurs.lesson04.OrderItem;
import pl.kurs.lesson04.OrderValidator;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * LESSON 5 — Service: OrderService
 *
 * Full business logic for placing orders.
 * Combines EVERYTHING from previous lessons:
 * - Domain model (lesson 1)
 * - Interfaces and polymorphism — DiscountStrategy (lesson 2)
 * - Enum — OrderStatus with transitions (lesson 2)
 * - Validation — OrderValidator (lesson 4)
 *
 * THEORY:
 * Service Layer — the layer responsible for business logic.
 * A service:
 * - Does NOT hold UI state
 * - Does NOT connect to the database directly (in a real application)
 * - Coordinates operations on domain objects
 * - Validates input data
 * - Manages state (here: list of orders)
 *
 * Dependency Injection via constructor:
 * Instead of creating dependencies inside the class (new OrderValidator()),
 * we pass them through the constructor. This way:
 * - Easy to test (we can substitute with a mock)
 * - The class is independent of a specific implementation
 *
 * YOUR TASK: Implement the methods marked with // TODO below.
 * Read the tests in OrderServiceTest.java to understand expected behavior.
 */
public class OrderService {

    private final OrderValidator validator;
    private final List<Order> orders = new ArrayList<>();

    public OrderService(OrderValidator validator) {
        this.validator = validator;
    }

    /**
     * Places an order.
     *
     * Steps:
     * 1. Validate the order (validator.validate)
     * 2. Create an Order object
     * 3. Calculate the price (calculateTotal) and set it on the order
     * 4. Apply discount (if strategy != null, set it on the order)
     * 5. Change status to CONFIRMED
     * 6. Decrease product stock (product.decreaseStock)
     * 7. Add the order to the orders list
     * 8. Return the order
     */
    public Order placeOrder(Customer customer, List<OrderItem> items, DiscountStrategy discountStrategy) {
        // TODO: Implement this method
        // 1. validator.validate(items, customer.getEmail())
        // 2. Create Order object
        // 3. Calculate total price
        // 4. Apply discount (if strategy != null), otherwise set NoDiscount
        // 5. Set total price and status to CONFIRMED
        // 6. Decrease stock for each item
        // 7. Add order to list and return it
        return null;
    }

    /**
     * Cancels an order.
     *
     * Steps:
     * 1. Check if the current status allows transition to CANCELLED (canTransitionTo)
     *    If not — throw IllegalStateException
     * 2. Change status to CANCELLED
     * 3. Restore product stock (product.increaseStock)
     */
    public void cancelOrder(Order order) {
        // TODO: Implement this method
        // 1. Check if status allows transition to CANCELLED (canTransitionTo)
        //    If not → throw IllegalStateException
        // 2. Set status to CANCELLED
        // 3. Restore stock for each item (increaseStock)
    }

    /**
     * Changes the order status.
     * Checks if the transition is allowed (canTransitionTo).
     * If not — throws IllegalStateException with a description.
     */
    public void changeStatus(Order order, OrderStatus newStatus) {
        // TODO: Implement this method
        // 1. Check if status allows transition (canTransitionTo)
        //    If not → throw IllegalStateException
        // 2. Set the new status
    }

    /**
     * Calculates the total of items (price * quantity, for each item).
     */
    BigDecimal calculateTotal(List<OrderItem> items) {
        // TODO: Calculate total: sum of (price * quantity) for each item
        return BigDecimal.ZERO;
    }

    /**
     * Returns all orders (unmodifiable copy).
     */
    public List<Order> getAllOrders() {
        return Collections.unmodifiableList(orders);
    }

    /**
     * Returns the number of orders.
     */
    public int getOrderCount() {
        return orders.size();
    }
}
