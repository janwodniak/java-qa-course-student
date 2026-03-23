package pl.kurs.lesson02;

import java.math.BigDecimal;

/**
 * LESSON 2 — Implementation: Fixed Amount Discount
 *
 * A fixed discount (e.g. "$20 off").
 * The discount cannot exceed the original price!
 * If the price is 15.00 and the discount is 20.00, return 15.00 (not negative).
 *
 * YOUR TASK: Implement constructor validation and both methods below.
 * Validation: amount must be > 0, otherwise throw IllegalArgumentException.
 */
public class FixedAmountDiscount implements DiscountStrategy {

    private final BigDecimal amount;

    public FixedAmountDiscount(BigDecimal amount) {
        // TODO: Validate amount (must be > 0, not null)
        // If invalid → throw IllegalArgumentException
        this.amount = amount;
    }

    @Override
    public BigDecimal calculateDiscount(BigDecimal originalPrice) {
        // TODO: Return the discount amount
        // Important: discount cannot exceed the price! Use originalPrice.min(amount)
        return null;
    }

    @Override
    public String getDescription() {
        // TODO: Return description of the discount
        return null;
    }
}
