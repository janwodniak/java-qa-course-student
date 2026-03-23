# Lesson 1 — Collections and Domain Model

> Package: `pl.kurs.lesson01`

## Goal

Build an online store domain model — `Product`, `Customer`. Manage a product catalog using collections.

## Theory

- **List** — ordered collection, allows duplicates
- **Set** — unordered collection, does NOT allow duplicates (that's why `equals`/`hashCode` is needed!)
- **Map** — key-value pairs, fast lookup by key
- **BigDecimal** — for financial calculations, never use `double` (precision issues)
- **equals/hashCode** — needed so that collections (`Set`, `Map`) compare objects correctly

## Files to edit

- `src/main/java/pl/kurs/lesson01/model/Product.java`
- `src/main/java/pl/kurs/lesson01/model/Customer.java`
- `src/main/java/pl/kurs/lesson01/ProductCatalog.java`

## Test files (DO NOT edit)

- `src/test/java/pl/kurs/lesson01/ProductTest.java`
- `src/test/java/pl/kurs/lesson01/CustomerTest.java`
- `src/test/java/pl/kurs/lesson01/ProductCatalogTest.java`

---

## Step 1: Product.java

Open `Product.java` and find the methods marked with `// TODO`.

### a) `decreaseStock(int quantity)`
- Decrease `stockQuantity` by the given amount
- If `quantity <= 0` → throw `IllegalArgumentException`
- If `quantity > stockQuantity` → throw `IllegalArgumentException`

### b) `increaseStock(int quantity)`
- Increase `stockQuantity` by the given amount
- If `quantity <= 0` → throw `IllegalArgumentException`

### c) `isAvailable()`
- Return `true` if `stockQuantity > 0`

### d) `equals(Object o)` and `hashCode()`
- Two products are equal if they have the same `id`
- Pattern:

```java
@Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Product product = (Product) o;
    return Objects.equals(id, product.id);
}

@Override
public int hashCode() {
    return Objects.hash(id);
}
```

> **Why equals/hashCode?** Without them, `Set` and `Map` won't correctly recognize duplicates. This is crucial for collections!

🧪 **Verify:** `mvn test -Dtest="pl.kurs.lesson01.ProductTest"`

---

## Step 2: Customer.java

### a) `getFullName()`
- Return `firstName + " " + lastName`

### b) `equals(Object o)` and `hashCode()`
- Compare by `id` (same pattern as in Product)

🧪 **Verify:** `mvn test -Dtest="pl.kurs.lesson01.CustomerTest"`

---

## Step 3: ProductCatalog.java

Manages products in a `Map<Long, Product>` (key = product ID).

### a) `addProduct(Product product)`
- Add to map: `products.put(product.getId(), product)`
- If `product` is null → throw `IllegalArgumentException`
- If product with same ID already exists → throw `IllegalArgumentException`

### b) `removeProduct(Long productId)`
- Remove from map: `products.remove(productId)`
- If product not found → throw `IllegalArgumentException`

### c) `findById(Long id)`
- Return `Optional.ofNullable(products.get(id))`

### d) `getProductsByCategory(String category)`
- Filter map values by category
- Return as `List<Product>`

### e) `getAllProducts()`
- Return a new list with all products from the map

### f) `size()` and `isEmpty()`
- Delegate to the map: `products.size()`, `products.isEmpty()`

🧪 **Verify:** `mvn test -Dtest="pl.kurs.lesson01.ProductCatalogTest"`

---

✅ **Full lesson 1:** `mvn test -Dtest="pl.kurs.lesson01.*"`
