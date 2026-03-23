package pl.kurs.lesson05;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import pl.kurs.lesson01.model.Customer;
import pl.kurs.lesson01.model.Product;
import pl.kurs.lesson02.*;
import pl.kurs.lesson04.OrderItem;
import pl.kurs.lesson04.OrderValidator;
import pl.kurs.lesson04.exception.InvalidOrderException;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lesson 5 — OrderService")
class OrderServiceTest {

    private OrderService service;
    private Customer customer;
    private Product jersey;
    private Product bottle;

    @BeforeEach
    void setUp() {
        service = new OrderService(new OrderValidator());
        customer = new Customer(1L, "Anna", "Nowak", "anna@test.com");
        jersey = new Product(1L, "Cycling Jersey", new BigDecimal("100.00"), "clothing", 10);
        bottle = new Product(2L, "Water Bottle", new BigDecimal("40.00"), "accessories", 20);
    }

    @Nested
    @DisplayName("placeOrder()")
    class PlaceOrder {

        @Test
        @DisplayName("should place order and return Order with correct total")
        void shouldPlaceOrderWithCorrectTotal() {
            List<OrderItem> items = List.of(
                    new OrderItem(jersey, 2),  // 2 × 100 = 200
                    new OrderItem(bottle, 1)    // 1 × 40 = 40
            );

            Order order = service.placeOrder(customer, items, null);

            assertNotNull(order);
            assertEquals(new BigDecimal("240.00"), order.getTotalPrice());
            assertEquals(OrderStatus.CONFIRMED, order.getStatus());
            assertEquals(1, service.getOrderCount());
        }

        @Test
        @DisplayName("should apply percentage discount")
        void shouldApplyPercentageDiscount() {
            List<OrderItem> items = List.of(new OrderItem(jersey, 2)); // 200.00

            Order order = service.placeOrder(customer, items, new PercentageDiscount(10));

            assertEquals(new BigDecimal("180.00"), order.getTotalPrice()); // 200 - 20 = 180
        }

        @Test
        @DisplayName("should apply fixed amount discount")
        void shouldApplyFixedDiscount() {
            List<OrderItem> items = List.of(new OrderItem(jersey, 2)); // 200.00

            Order order = service.placeOrder(customer, items, new FixedAmountDiscount(new BigDecimal("30.00")));

            assertEquals(new BigDecimal("170.00"), order.getTotalPrice()); // 200 - 30 = 170
        }

        @Test
        @DisplayName("should set NoDiscount when strategy is null")
        void shouldSetNoDiscountWhenNull() {
            List<OrderItem> items = List.of(new OrderItem(jersey, 1));

            Order order = service.placeOrder(customer, items, null);

            assertNotNull(order.getDiscountStrategy());
            assertInstanceOf(NoDiscount.class, order.getDiscountStrategy());
        }

        @Test
        @DisplayName("should decrease stock")
        void shouldDecreaseStock() {
            List<OrderItem> items = List.of(
                    new OrderItem(jersey, 3),
                    new OrderItem(bottle, 5)
            );

            service.placeOrder(customer, items, null);

            assertEquals(7, jersey.getStockQuantity());  // 10 - 3
            assertEquals(15, bottle.getStockQuantity());  // 20 - 5
        }

        @Test
        @DisplayName("should throw for invalid order")
        void shouldThrowForInvalidOrder() {
            assertThrows(InvalidOrderException.class,
                    () -> service.placeOrder(customer, List.of(), null));
        }
    }

    @Nested
    @DisplayName("cancelOrder()")
    class CancelOrder {

        @Test
        @DisplayName("should cancel order and restore stock")
        void shouldCancelAndRestoreStock() {
            List<OrderItem> items = List.of(new OrderItem(jersey, 3));
            Order order = service.placeOrder(customer, items, null);

            assertEquals(7, jersey.getStockQuantity()); // after placing

            service.cancelOrder(order);

            assertEquals(OrderStatus.CANCELLED, order.getStatus());
            assertEquals(10, jersey.getStockQuantity()); // restored
        }

        @Test
        @DisplayName("should not allow cancelling a delivered order")
        void shouldNotCancelDeliveredOrder() {
            List<OrderItem> items = List.of(new OrderItem(jersey, 1));
            Order order = service.placeOrder(customer, items, null);

            // Transition to DELIVERED
            service.changeStatus(order, OrderStatus.PAID);
            service.changeStatus(order, OrderStatus.SHIPPED);
            service.changeStatus(order, OrderStatus.DELIVERED);

            assertThrows(IllegalStateException.class, () -> service.cancelOrder(order));
        }
    }

    @Nested
    @DisplayName("changeStatus()")
    class ChangeStatus {

        @Test
        @DisplayName("should allow valid status transitions")
        void shouldAllowValidTransition() {
            List<OrderItem> items = List.of(new OrderItem(jersey, 1));
            Order order = service.placeOrder(customer, items, null);

            service.changeStatus(order, OrderStatus.PAID);
            assertEquals(OrderStatus.PAID, order.getStatus());

            service.changeStatus(order, OrderStatus.SHIPPED);
            assertEquals(OrderStatus.SHIPPED, order.getStatus());

            service.changeStatus(order, OrderStatus.DELIVERED);
            assertEquals(OrderStatus.DELIVERED, order.getStatus());
        }

        @Test
        @DisplayName("should throw for invalid transition")
        void shouldThrowForInvalidTransition() {
            List<OrderItem> items = List.of(new OrderItem(jersey, 1));
            Order order = service.placeOrder(customer, items, null);

            // CONFIRMED -> SHIPPED (skipping PAID) — not allowed
            assertThrows(IllegalStateException.class,
                    () -> service.changeStatus(order, OrderStatus.SHIPPED));
        }
    }

    @Nested
    @DisplayName("calculateTotal()")
    class CalculateTotal {

        @Test
        @DisplayName("should calculate total: price × quantity")
        void shouldCalculateTotal() {
            List<OrderItem> items = List.of(
                    new OrderItem(jersey, 3),  // 3 × 100 = 300
                    new OrderItem(bottle, 2)    // 2 × 40 = 80
            );

            BigDecimal total = service.calculateTotal(items);
            assertEquals(new BigDecimal("380.00"), total);
        }

        @Test
        @DisplayName("single item")
        void shouldCalculateForSingleItem() {
            List<OrderItem> items = List.of(new OrderItem(jersey, 1));

            BigDecimal total = service.calculateTotal(items);
            assertEquals(new BigDecimal("100.00"), total);
        }
    }
}
