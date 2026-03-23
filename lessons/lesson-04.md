# Lesson 4 — Exceptions and Validation

> Package: `pl.kurs.lesson04`

## Goal

Implement an order validator using custom exceptions and the Guard Clause pattern.

## Theory

- **Checked exceptions** — must be declared in method signature (`throws`), must be caught
- **Unchecked exceptions** (`RuntimeException`) — don't need to be declared, used for programming errors
- **Custom exceptions** — create your own exception classes for specific business errors
- **Guard Clause** — validate at the beginning of a method, throw immediately if invalid

### Guard Clause pattern:
```java
public void doSomething(String name) {
    if (name == null || name.isBlank()) {
        throw new IllegalArgumentException("Name cannot be empty");
    }
    // here we know name is valid — continue with logic
}
```

## File to edit

- `src/main/java/pl/kurs/lesson04/OrderValidator.java`

## Pre-built files (read, DO NOT edit)

- `exception/InvalidOrderException.java` — custom exception for validation errors (stores field name)
- `exception/ProductOutOfStockException.java` — custom exception for out-of-stock products
- `OrderItem.java` — model class (product + quantity)

## Test file (DO NOT edit)

- `src/test/java/pl/kurs/lesson04/OrderValidatorTest.java`

---

## Implementing `validate(List<OrderItem> items, String customerEmail)`

Check in order (order matters!):

### 1. Items list validation
- `items == null || items.isEmpty()` → throw `InvalidOrderException("items", "...")`
- `items.size() > MAX_ITEMS_PER_ORDER` → throw `InvalidOrderException("items", "...")`

### 2. Each item validation (loop)
For each `OrderItem`:
- `item.getProduct() == null` → throw `InvalidOrderException("product", "...")`
- `item.getQuantity() <= 0 || item.getQuantity() > MAX_QUANTITY_PER_ITEM` → throw `InvalidOrderException("quantity", "...")`
- `item.getProduct().getStockQuantity() < item.getQuantity()` → throw `ProductOutOfStockException(id, name)`

> **Important:** Check `product == null` BEFORE `quantity` and stock, because you need the product to not be null to access its fields.

### 3. Email validation
- `customerEmail == null || customerEmail.isBlank() || !customerEmail.contains("@")` → throw `InvalidOrderException("email", "...")`

---

🧪 **Verify:** `mvn test -Dtest="pl.kurs.lesson04.*"`
