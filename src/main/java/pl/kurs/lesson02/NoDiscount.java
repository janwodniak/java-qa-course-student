package pl.kurs.lesson02;

import java.math.BigDecimal;

/**
 * LESSON 2 — Implementation: No Discount
 *
 * This strategy gives NO discount — always returns 0.
 *
 * YOUR TASK: Implement both methods below.
 * This is the simplest implementation of DiscountStrategy.
 */
public class NoDiscount implements DiscountStrategy {

    @Override
    public BigDecimal calculateDiscount(BigDecimal originalPrice) {
        // TODO: Return BigDecimal.ZERO (no discount)
        return null;
    }

    @Override
    public String getDescription() {
        // TODO: Return "No discount"
        return null;
    }
}
