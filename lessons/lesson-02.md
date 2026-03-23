# Lesson 2 — Interfaces, Enums and Polymorphism

> Package: `pl.kurs.lesson02`

## Goal

Implement discount strategies using the Strategy Pattern. Learn how interfaces enable polymorphism.

## Theory

- **Interface** — a "contract" that says WHAT an object can do, but not HOW
- **Polymorphism** — multiple classes implementing the same interface, each differently
- **Strategy Pattern** — instead of one big if/else, separate classes per strategy
- **Enum** — a special type with a fixed set of constant values (safer than strings)

## Files to edit

- `src/main/java/pl/kurs/lesson02/NoDiscount.java`
- `src/main/java/pl/kurs/lesson02/PercentageDiscount.java`
- `src/main/java/pl/kurs/lesson02/FixedAmountDiscount.java`

## Pre-built files (read, DO NOT edit)

- `DiscountStrategy.java` — the interface (read it first!)
- `OrderStatus.java` — enum with state transition logic

## Test files (DO NOT edit)

- `src/test/java/pl/kurs/lesson02/DiscountStrategyTest.java`
- `src/test/java/pl/kurs/lesson02/OrderStatusTest.java`

---

## Before you start

Open `DiscountStrategy.java` — it defines the CONTRACT:
- `calculateDiscount(BigDecimal originalPrice)` → returns the discount amount
- `getDescription()` → returns a human-readable description

Open `OrderStatus.java` — an enum with `canTransitionTo()` method. Study how state transitions work.

---

## Step 1: NoDiscount.java

The simplest implementation:
- `calculateDiscount()` → return `BigDecimal.ZERO`
- `getDescription()` → return `"No discount"`

---

## Step 2: PercentageDiscount.java

### Constructor:
- Validate: `percentage > 0 && percentage <= 100`, otherwise → `IllegalArgumentException`
- Assign: `this.percentage = percentage`

### calculateDiscount():
```java
return originalPrice.multiply(BigDecimal.valueOf(percentage))
        .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
```

### getDescription():
- Return a string describing the discount, e.g. `"Discount 10%"`

---

## Step 3: FixedAmountDiscount.java

### Constructor:
- Validate: `amount` must be > 0, otherwise → `IllegalArgumentException`

### calculateDiscount():
- The discount cannot exceed the original price! Use `originalPrice.min(amount)`
- Example: price = 15.00, discount = 20.00 → return 15.00 (not 20.00)

### getDescription():
- Return a string describing the discount amount

---

🧪 **Verify:** `mvn test -Dtest="pl.kurs.lesson02.*"`
