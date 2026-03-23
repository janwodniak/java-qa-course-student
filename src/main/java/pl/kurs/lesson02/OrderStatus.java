package pl.kurs.lesson02;

/**
 * LESSON 2 — Enum: OrderStatus
 *
 * THEORY:
 * An enum is a special type in Java — a list of constant values.
 * Instead of writing status as a String ("new", "paid", "shipped") — which is error-prone —
 * we define an enum with specific values.
 *
 * An enum can have:
 * - fields (e.g. a display name)
 * - a constructor (always private!)
 * - methods
 *
 * EXAMPLE IMPLEMENTATION (reference solution):
 * This enum is fully implemented with state transition logic.
 */
public enum OrderStatus {

    NEW("New"),
    CONFIRMED("Confirmed"),
    PAID("Paid"),
    SHIPPED("Shipped"),
    DELIVERED("Delivered"),
    CANCELLED("Cancelled");

    private final String displayName;

    OrderStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Checks if a transition from the current status to the target is allowed.
     * Allowed transitions:
     * NEW -> CONFIRMED, CANCELLED
     * CONFIRMED -> PAID, CANCELLED
     * PAID -> SHIPPED, CANCELLED
     * SHIPPED -> DELIVERED
     * DELIVERED -> (none — final state)
     * CANCELLED -> (none — final state)
     */
    public boolean canTransitionTo(OrderStatus target) {
        return switch (this) {
            case NEW -> target == CONFIRMED || target == CANCELLED;
            case CONFIRMED -> target == PAID || target == CANCELLED;
            case PAID -> target == SHIPPED || target == CANCELLED;
            case SHIPPED -> target == DELIVERED;
            case DELIVERED, CANCELLED -> false;
        };
    }
}
