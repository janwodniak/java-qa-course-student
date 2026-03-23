package pl.kurs.lesson02;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lesson 2 — OrderStatus")
class OrderStatusTest {

    @Test
    @DisplayName("NEW should be able to transition to CONFIRMED")
    void newCanTransitionToConfirmed() {
        assertTrue(OrderStatus.NEW.canTransitionTo(OrderStatus.CONFIRMED));
    }

    @Test
    @DisplayName("NEW should be able to transition to CANCELLED")
    void newCanTransitionToCancelled() {
        assertTrue(OrderStatus.NEW.canTransitionTo(OrderStatus.CANCELLED));
    }

    @Test
    @DisplayName("NEW should NOT be able to transition to PAID")
    void newCannotTransitionToPaid() {
        assertFalse(OrderStatus.NEW.canTransitionTo(OrderStatus.PAID));
    }

    @Test
    @DisplayName("PAID should be able to transition to SHIPPED")
    void paidCanTransitionToShipped() {
        assertTrue(OrderStatus.PAID.canTransitionTo(OrderStatus.SHIPPED));
    }

    @Test
    @DisplayName("DELIVERED is a final state — no transitions allowed")
    void deliveredIsFinal() {
        for (OrderStatus status : OrderStatus.values()) {
            assertFalse(OrderStatus.DELIVERED.canTransitionTo(status));
        }
    }

    @Test
    @DisplayName("CANCELLED is a final state — no transitions allowed")
    void cancelledIsFinal() {
        for (OrderStatus status : OrderStatus.values()) {
            assertFalse(OrderStatus.CANCELLED.canTransitionTo(status));
        }
    }

    @Test
    @DisplayName("displayName should return English name")
    void shouldReturnDisplayName() {
        assertEquals("New", OrderStatus.NEW.getDisplayName());
        assertEquals("Cancelled", OrderStatus.CANCELLED.getDisplayName());
    }
}
