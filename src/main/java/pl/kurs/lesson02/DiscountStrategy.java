package pl.kurs.lesson02;

import java.math.BigDecimal;

/**
 * LESSON 2 — Interface: DiscountStrategy
 *
 * THEORY:
 * An interface is a "contract" — it says WHAT an object can do, but not HOW.
 * This allows us to have many different implementations of the same interface.
 *
 * This is the Strategy Pattern — instead of one big if/else for discount type,
 * we have separate classes implementing the same interface.
 *
 * See NoDiscount, PercentageDiscount, FixedAmountDiscount for implementations.
 */
public interface DiscountStrategy {

    /**
     * Calculates the discount amount for the given price.
     * Returns the discount amount (not the price after discount!).
     *
     * @param originalPrice the original price
     * @return the discount amount (e.g. 20.00 for 10% of 200.00)
     */
    BigDecimal calculateDiscount(BigDecimal originalPrice);

    /**
     * Returns a human-readable description of the discount strategy.
     */
    String getDescription();
}
