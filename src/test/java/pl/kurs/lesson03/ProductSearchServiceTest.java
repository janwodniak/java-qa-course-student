package pl.kurs.lesson03;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import pl.kurs.lesson01.model.Product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lesson 3 — ProductSearchService (Stream API)")
class ProductSearchServiceTest {

    private ProductSearchService service;

    @BeforeEach
    void setUp() {
        List<Product> products = List.of(
                new Product(1L, "Cycling Jersey Pro", new BigDecimal("149.99"), "clothing", 20),
                new Product(2L, "Padded Shorts", new BigDecimal("199.99"), "clothing", 15),
                new Product(3L, "Water Bottle 750ml", new BigDecimal("39.99"), "accessories", 50),
                new Product(4L, "Front LED Light", new BigDecimal("89.99"), "electronics", 30),
                new Product(5L, "Aero Helmet", new BigDecimal("399.99"), "accessories", 0),
                new Product(6L, "Summer Gloves", new BigDecimal("59.99"), "clothing", 40),
                new Product(7L, "GPS Computer", new BigDecimal("599.99"), "electronics", 10)
        );
        service = new ProductSearchService(products);
    }

    @Nested
    @DisplayName("findByCategory()")
    class FindByCategory {

        @Test
        @DisplayName("should find 3 products in the clothing category")
        void shouldFindClothingProducts() {
            List<Product> result = service.findByCategory("clothing");
            assertEquals(3, result.size());
        }

        @Test
        @DisplayName("should return empty list for unknown category")
        void shouldReturnEmptyForUnknownCategory() {
            List<Product> result = service.findByCategory("food");
            assertTrue(result.isEmpty());
        }
    }

    @Nested
    @DisplayName("findByPriceRange()")
    class FindByPriceRange {

        @Test
        @DisplayName("should find products in range 50-200")
        void shouldFindProductsInRange() {
            List<Product> result = service.findByPriceRange(
                    new BigDecimal("50.00"), new BigDecimal("200.00"));
            assertEquals(4, result.size());
        }

        @Test
        @DisplayName("should include boundaries (inclusive)")
        void shouldIncludeBoundaries() {
            List<Product> result = service.findByPriceRange(
                    new BigDecimal("39.99"), new BigDecimal("39.99"));
            assertEquals(1, result.size());
            assertEquals("Water Bottle 750ml", result.get(0).getName());
        }
    }

    @Nested
    @DisplayName("searchByName()")
    class SearchByName {

        @Test
        @DisplayName("should find products by name fragment (case-insensitive)")
        void shouldSearchCaseInsensitive() {
            List<Product> result = service.searchByName("jersey");
            assertEquals(1, result.size());
            assertEquals("Cycling Jersey Pro", result.get(0).getName());
        }

        @Test
        @DisplayName("should find multiple results")
        void shouldFindMultipleResults() {
            List<Product> result = service.searchByName("l");
            assertTrue(result.size() >= 2); // Water Bottle 750ml, Front LED Light, Summer Gloves...
        }
    }

    @Nested
    @DisplayName("sortByPrice()")
    class SortByPrice {

        @Test
        @DisplayName("ascending — cheapest first")
        void shouldSortAscending() {
            List<Product> result = service.sortByPriceAscending();
            assertEquals("Water Bottle 750ml", result.get(0).getName());
            assertEquals("GPS Computer", result.get(result.size() - 1).getName());
        }

        @Test
        @DisplayName("descending — most expensive first")
        void shouldSortDescending() {
            List<Product> result = service.sortByPriceDescending();
            assertEquals("GPS Computer", result.get(0).getName());
            assertEquals("Water Bottle 750ml", result.get(result.size() - 1).getName());
        }
    }

    @Nested
    @DisplayName("findMostExpensive() and findCheapest()")
    class MinMax {

        @Test
        @DisplayName("most expensive should be GPS Computer (599.99)")
        void shouldFindMostExpensive() {
            Optional<Product> result = service.findMostExpensive();
            assertTrue(result.isPresent());
            assertEquals("GPS Computer", result.get().getName());
        }

        @Test
        @DisplayName("cheapest should be Water Bottle (39.99)")
        void shouldFindCheapest() {
            Optional<Product> result = service.findCheapest();
            assertTrue(result.isPresent());
            assertEquals("Water Bottle 750ml", result.get().getName());
        }

        @Test
        @DisplayName("empty list — returns Optional.empty()")
        void shouldReturnEmptyForEmptyList() {
            ProductSearchService emptyService = new ProductSearchService(List.of());
            assertTrue(emptyService.findMostExpensive().isEmpty());
            assertTrue(emptyService.findCheapest().isEmpty());
        }
    }

    @Nested
    @DisplayName("averagePrice()")
    class AveragePrice {

        @Test
        @DisplayName("should calculate average price")
        void shouldCalculateAverage() {
            OptionalDouble avg = service.averagePrice();
            assertTrue(avg.isPresent());
            // (149.99 + 199.99 + 39.99 + 89.99 + 399.99 + 59.99 + 599.99) / 7 = ~219.99
            assertEquals(219.99, avg.getAsDouble(), 0.01);
        }

        @Test
        @DisplayName("empty list — returns empty OptionalDouble")
        void shouldReturnEmptyForEmptyList() {
            ProductSearchService emptyService = new ProductSearchService(List.of());
            assertTrue(emptyService.averagePrice().isEmpty());
        }
    }

    @Nested
    @DisplayName("groupByCategory()")
    class GroupByCategory {

        @Test
        @DisplayName("should group products by category")
        void shouldGroupByCategory() {
            Map<String, List<Product>> groups = service.groupByCategory();
            assertEquals(3, groups.size());
            assertEquals(3, groups.get("clothing").size());
            assertEquals(2, groups.get("accessories").size());
            assertEquals(2, groups.get("electronics").size());
        }
    }

    @Nested
    @DisplayName("getAllCategories()")
    class GetAllCategories {

        @Test
        @DisplayName("should return unique categories sorted alphabetically")
        void shouldReturnSortedUniqueCategories() {
            List<String> categories = service.getAllCategories();
            assertEquals(List.of("accessories", "clothing", "electronics"), categories);
        }
    }

    @Nested
    @DisplayName("findAvailable()")
    class FindAvailable {

        @Test
        @DisplayName("should return only products with stock > 0")
        void shouldReturnOnlyAvailableProducts() {
            List<Product> result = service.findAvailable();
            assertEquals(6, result.size()); // Aero Helmet has stock=0
            assertTrue(result.stream().noneMatch(p -> p.getName().equals("Aero Helmet")));
        }
    }

    @Nested
    @DisplayName("calculateTotalInventoryValue()")
    class TotalInventoryValue {

        @Test
        @DisplayName("should calculate total inventory value")
        void shouldCalculateTotalValue() {
            BigDecimal total = service.calculateTotalInventoryValue();
            // 149.99*20 + 199.99*15 + 39.99*50 + 89.99*30 + 399.99*0 + 59.99*40 + 599.99*10
            // = 2999.80 + 2999.85 + 1999.50 + 2699.70 + 0 + 2399.60 + 5999.90 = 19098.35
            assertEquals(new BigDecimal("19098.35"), total);
        }
    }
}
