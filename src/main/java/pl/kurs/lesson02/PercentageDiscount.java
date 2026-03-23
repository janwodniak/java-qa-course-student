package pl.kurs.lesson02;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * LESSON 2 — Implementation: Percentage Discount
 *
 * THEORY:
 * BigDecimal.divide() requires a RoundingMode — how to round the result.
 * In finance, HALF_UP is most common (round up from 5).
 *
 * YOUR TASK: Implement constructor validation and both methods below.
 * Example: PercentageDiscount(10) for price 200.00 gives discount 20.00.
 *
 * Validation:
 * - percentage must be > 0 and <= 100, otherwise throw IllegalArgumentException
 */
public class PercentageDiscount implements DiscountStrategy {

    private final int percentage;

    public PercentageDiscount(int percentage) {
        // TODO: Validate percentage (must be > 0 and <= 100)
        // If invalid → throw IllegalArgumentException
        this.percentage = percentage;
    }

    @Override
    public BigDecimal calculateDiscount(BigDecimal originalPrice) {
        // TODO: Calculate percentage discount
        // Formula: originalPrice * percentage / 100, rounded HALF_UP to 2 decimal places
        // Hint: use .multiply() and .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP)
        return null;
    }

    @Override
    public String getDescription() {
        // TODO: Return description, e.g. "Discount 10%"
        return null;
    }
}
