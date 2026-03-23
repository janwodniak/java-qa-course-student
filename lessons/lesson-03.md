# Lesson 3 — Stream API and Data Operations

> Package: `pl.kurs.lesson03`

## Goal

Implement a product search service using Java Stream API — filtering, sorting, aggregation, grouping.

## Theory

Stream API is a powerful tool for processing collections:

| Operation | Description |
|-----------|-------------|
| `filter(predicate)` | Filters elements matching a condition |
| `map(function)` | Transforms each element |
| `sorted(comparator)` | Sorts elements |
| `collect(collector)` | Collects result into a collection |
| `reduce()` | Reduces to a single value |
| `findFirst()` | Returns the first element (`Optional`) |
| `distinct()` | Removes duplicates |
| `mapToDouble()` | Converts to `DoubleStream` (for `average()`, `sum()`) |

### Collectors:
- `Collectors.toList()` — collect to a list
- `Collectors.groupingBy()` — group by a key

## Stream API Cheat Sheet

```java
// Filtering
list.stream().filter(x -> condition).collect(Collectors.toList());

// Mapping (transformation)
list.stream().map(x -> x.getName()).collect(Collectors.toList());

// Sorting
list.stream().sorted(Comparator.comparing(Product::getPrice)).collect(Collectors.toList());

// Min/Max
list.stream().max(Comparator.comparing(Product::getPrice)); // → Optional<Product>

// Average
list.stream().mapToDouble(x -> x.getPrice().doubleValue()).average(); // → OptionalDouble

// Grouping
list.stream().collect(Collectors.groupingBy(Product::getCategory)); // → Map<String, List<Product>>

// Reduce (sum)
list.stream().map(x -> calculation).reduce(BigDecimal.ZERO, BigDecimal::add);

// Unique + sorted
list.stream().map(x -> x.getCategory()).distinct().sorted().collect(Collectors.toList());
```

## File to edit

- `src/main/java/pl/kurs/lesson03/ProductSearchService.java`

## Test file (DO NOT edit)

- `src/test/java/pl/kurs/lesson03/ProductSearchServiceTest.java`

---

## Implementation — go in order

1. **`findByCategory(category)`** — `filter` by `getCategory().equals(category)`
2. **`findByPriceRange(min, max)`** — `filter` with `compareTo`: `price >= min && price <= max`
3. **`searchByName(query)`** — `filter` with `getName().toLowerCase().contains(query.toLowerCase())`
4. **`sortByPriceAscending()`** — `sorted(Comparator.comparing(Product::getPrice))`
5. **`sortByPriceDescending()`** — add `.reversed()` to the comparator
6. **`findMostExpensive()`** — `max(Comparator.comparing(Product::getPrice))`
7. **`findCheapest()`** — `min(...)`
8. **`averagePrice()`** — `mapToDouble(p -> p.getPrice().doubleValue()).average()`
9. **`groupByCategory()`** — `collect(Collectors.groupingBy(Product::getCategory))`
10. **`getAllCategories()`** — `map → distinct → sorted → collect`
11. **`findAvailable()`** — `filter(Product::isAvailable)`
12. **`calculateTotalInventoryValue()`** — `map(p → price * quantity).reduce(ZERO, BigDecimal::add)`

---

🧪 **Verify:** `mvn test -Dtest="pl.kurs.lesson03.*"`
