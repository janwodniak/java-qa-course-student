package pl.kurs.lesson02;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lesson 2 — DiscountStrategy")
class DiscountStrategyTest {

    @Nested
    @DisplayName("NoDiscount")
    class NoDiscountTest {

        @Test
        @DisplayName("should return zero discount")
        void shouldReturnZeroDiscount() {
            DiscountStrategy strategy = new NoDiscount();
            BigDecimal discount = strategy.calculateDiscount(new BigDecimal("200.00"));
            assertEquals(BigDecimal.ZERO, discount);
        }

        @Test
        @DisplayName("description should be 'No discount'")
        void shouldHaveCorrectDescription() {
            DiscountStrategy strategy = new NoDiscount();
            assertEquals("No discount", strategy.getDescription());
        }
    }

    @Nested
    @DisplayName("PercentageDiscount")
    class PercentageDiscountTest {

        @Test
        @DisplayName("10% of 200.00 should give discount 20.00")
        void shouldCalculate10PercentDiscount() {
            DiscountStrategy strategy = new PercentageDiscount(10);
            BigDecimal discount = strategy.calculateDiscount(new BigDecimal("200.00"));
            assertEquals(new BigDecimal("20.00"), discount);
        }

        @Test
        @DisplayName("25% of 80.00 should give discount 20.00")
        void shouldCalculate25PercentDiscount() {
            DiscountStrategy strategy = new PercentageDiscount(25);
            BigDecimal discount = strategy.calculateDiscount(new BigDecimal("80.00"));
            assertEquals(new BigDecimal("20.00"), discount);
        }

        @Test
        @DisplayName("50% of 99.99 should give discount 50.00 (rounding)")
        void shouldRoundCorrectly() {
            DiscountStrategy strategy = new PercentageDiscount(50);
            BigDecimal discount = strategy.calculateDiscount(new BigDecimal("99.99"));
            assertEquals(new BigDecimal("50.00"), discount);
        }

        @Test
        @DisplayName("should throw for 0%")
        void shouldThrowForZeroPercent() {
            assertThrows(IllegalArgumentException.class, () -> new PercentageDiscount(0));
        }

        @Test
        @DisplayName("should throw for > 100%")
        void shouldThrowForOver100Percent() {
            assertThrows(IllegalArgumentException.class, () -> new PercentageDiscount(101));
        }

        @Test
        @DisplayName("should throw for negative percentage")
        void shouldThrowForNegativePercent() {
            assertThrows(IllegalArgumentException.class, () -> new PercentageDiscount(-5));
        }

        @Test
        @DisplayName("description should contain the percentage")
        void shouldHaveCorrectDescription() {
            DiscountStrategy strategy = new PercentageDiscount(10);
            assertEquals("Discount 10%", strategy.getDescription());
        }
    }

    @Nested
    @DisplayName("FixedAmountDiscount")
    class FixedAmountDiscountTest {

        @Test
        @DisplayName("$20 discount on 200.00 should give 20.00")
        void shouldCalculateFixedDiscount() {
            DiscountStrategy strategy = new FixedAmountDiscount(new BigDecimal("20.00"));
            BigDecimal discount = strategy.calculateDiscount(new BigDecimal("200.00"));
            assertEquals(new BigDecimal("20.00"), discount);
        }

        @Test
        @DisplayName("$50 discount on 30.00 should give 30.00 (cannot exceed price)")
        void shouldNotExceedOriginalPrice() {
            DiscountStrategy strategy = new FixedAmountDiscount(new BigDecimal("50.00"));
            BigDecimal discount = strategy.calculateDiscount(new BigDecimal("30.00"));
            assertEquals(new BigDecimal("30.00"), discount);
        }

        @Test
        @DisplayName("should throw for amount <= 0")
        void shouldThrowForZeroOrNegativeAmount() {
            assertThrows(IllegalArgumentException.class,
                    () -> new FixedAmountDiscount(BigDecimal.ZERO));
            assertThrows(IllegalArgumentException.class,
                    () -> new FixedAmountDiscount(new BigDecimal("-10")));
        }

        @Test
        @DisplayName("description should contain the amount")
        void shouldHaveCorrectDescription() {
            DiscountStrategy strategy = new FixedAmountDiscount(new BigDecimal("20.00"));
            assertEquals("Discount 20.00", strategy.getDescription());
        }
    }

    @Nested
    @DisplayName("Polymorphism")
    class PolymorphismTest {

        @Test
        @DisplayName("different strategies can be used interchangeably (polymorphism)")
        void shouldWorkPolymorphically() {
            BigDecimal price = new BigDecimal("100.00");

            DiscountStrategy[] strategies = {
                    new NoDiscount(),
                    new PercentageDiscount(15),
                    new FixedAmountDiscount(new BigDecimal("10.00"))
            };

            BigDecimal[] expectedDiscounts = {
                    new BigDecimal("0"),
                    new BigDecimal("15.00"),
                    new BigDecimal("10.00")
            };

            for (int i = 0; i < strategies.length; i++) {
                assertEquals(expectedDiscounts[i], strategies[i].calculateDiscount(price),
                        "Failed for strategy: " + strategies[i].getDescription());
            }
        }
    }
}
