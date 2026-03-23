# Lesson 5 — Services and Business Logic

> Package: `pl.kurs.lesson05`

## Goal

Implement `OrderService` — full order placement logic combining everything from previous lessons.

## Theory

- **Service Layer** — the layer responsible for business logic
- A service coordinates operations on domain objects, validates input, manages state
- **Dependency Injection via constructor** — pass dependencies through the constructor instead of creating them inside the class. This makes testing easier (you can substitute with mocks).

## File to edit

- `src/main/java/pl/kurs/lesson05/OrderService.java`

## Pre-built file (read, DO NOT edit)

- `Order.java` — the order model (read it to understand the structure)

## Test file (DO NOT edit)

- `src/test/java/pl/kurs/lesson05/OrderServiceTest.java`

---

## Step 1: `calculateTotal(List<OrderItem> items)`

Calculate the sum: `price × quantity` for each item.

```java
// With a loop:
BigDecimal total = BigDecimal.ZERO;
for (OrderItem item : items) {
    BigDecimal lineTotal = item.getProduct().getPrice()
            .multiply(BigDecimal.valueOf(item.getQuantity()));
    total = total.add(lineTotal);
}
return total;

// Or with streams:
return items.stream()
    .map(item -> item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
    .reduce(BigDecimal.ZERO, BigDecimal::add);
```

---

## Step 2: `placeOrder(Customer customer, List<OrderItem> items, DiscountStrategy discountStrategy)`

Full flow:

1. `validator.validate(items, customer.getEmail())`
2. `Order order = new Order(customer, items)`
3. `BigDecimal total = calculateTotal(items)`
4. If `discountStrategy != null`:
   - `order.setDiscountStrategy(discountStrategy)`
   - `total = total - discountStrategy.calculateDiscount(total)`
   - If `null`: `order.setDiscountStrategy(new NoDiscount())`
5. `order.setTotalPrice(total)`
6. `order.setStatus(OrderStatus.CONFIRMED)`
7. For each item: `item.getProduct().decreaseStock(item.getQuantity())`
8. `orders.add(order)`
9. `return order`

---

## Step 3: `cancelOrder(Order order)`

1. Check: `order.getStatus().canTransitionTo(OrderStatus.CANCELLED)`
   - If not → throw `IllegalStateException`
2. `order.setStatus(OrderStatus.CANCELLED)`
3. For each item: `item.getProduct().increaseStock(item.getQuantity())`

---

## Step 4: `changeStatus(Order order, OrderStatus newStatus)`

1. Check: `order.getStatus().canTransitionTo(newStatus)`
   - If not → throw `IllegalStateException`
2. `order.setStatus(newStatus)`

---

🧪 **Verify:** `mvn test -Dtest="pl.kurs.lesson05.*"`
