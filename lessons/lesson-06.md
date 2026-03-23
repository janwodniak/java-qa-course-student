# Lesson 6 — Testing with JUnit 5 (Deep Dive)

> Package: `pl.kurs.lesson06`

## Goal

Implement `ShoppingCart` by reading tests first (TDD approach). **No hints in the code** — your only source of truth is the test file.

## Theory

### Test-Driven Development (TDD)
1. **RED** — write a test that fails
2. **GREEN** — write minimal implementation to make the test pass
3. **REFACTOR** — improve the code, tests should still pass

### JUnit 5 Annotations
| Annotation | Description |
|------------|-------------|
| `@Test` | Marks a test method |
| `@BeforeEach` | Executed BEFORE each test (setup) |
| `@AfterEach` | Executed AFTER each test (cleanup) |
| `@BeforeAll` | Once before ALL tests (static!) |
| `@AfterAll` | Once after ALL tests (static!) |
| `@DisplayName` | Readable test name in reports |
| `@Nested` | Grouping tests into inner classes |
| `@ParameterizedTest` | Test with multiple data sets |
| `@ValueSource` | Data source for `@ParameterizedTest` |

### JUnit 5 Assertions
- `assertEquals(expected, actual)`
- `assertTrue` / `assertFalse`
- `assertThrows(ExceptionClass, () -> ...)`
- `assertDoesNotThrow(() -> ...)`
- `assertAll("group", () -> ..., () -> ...)` — checks ALL, does not stop at first failure

### AssertJ (fluent API)
- `assertThat(actual).isEqualTo(expected)`
- `assertThat(list).hasSize(3).contains(element)`
- `assertThatThrownBy(() -> ...).isInstanceOf(Exception.class)`

## File to edit

- `src/main/java/pl/kurs/lesson06/ShoppingCart.java`

## Test file (read CAREFULLY, DO NOT edit)

- `src/test/java/pl/kurs/lesson06/ShoppingCartTest.java`

---

## This lesson is different!

**Read EVERY test** and infer what each method should do. Here are some tips:

- The `items` map holds `Product → Integer` (quantity)
- `addProduct`: check null, check quantity > 0, check max limit of 10 per product
- `removeProduct`: check if product exists in cart, then remove
- `decreaseQuantity`: check if exists, calculate new qty, if ≤ 0 then remove entirely
- `getTotalPrice`: iterate over the map, sum `price × quantity`
- `getMostExpensiveProduct`: find max by price from cart keys
- `getTotalItemCount`: sum of all quantities

---

🧪 **Verify:** `mvn test -Dtest="pl.kurs.lesson06.*"`
