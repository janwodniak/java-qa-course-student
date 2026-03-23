package pl.kurs.lesson01;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.kurs.lesson01.model.Customer;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Lesson 1 — Customer")
class CustomerTest {

    @Test
    @DisplayName("getFullName() should return first and last name")
    void shouldReturnFullName() {
        Customer customer = new Customer(1L, "Anna", "Nowak", "anna@test.com");
        assertEquals("Anna Nowak", customer.getFullName());
    }

    @Test
    @DisplayName("setEmail() should change the email")
    void shouldChangeEmail() {
        Customer customer = new Customer(1L, "Anna", "Nowak", "anna@test.com");
        customer.setEmail("new@test.com");
        assertEquals("new@test.com", customer.getEmail());
    }

    @Test
    @DisplayName("two customers with the same ID should be equal")
    void shouldBeEqualWhenSameId() {
        Customer c1 = new Customer(1L, "Anna", "Nowak", "anna@test.com");
        Customer c2 = new Customer(1L, "Other", "Person", "other@test.com");
        assertEquals(c1, c2);
    }

    @Test
    @DisplayName("two customers with different IDs should not be equal")
    void shouldNotBeEqualWhenDifferentId() {
        Customer c1 = new Customer(1L, "Anna", "Nowak", "anna@test.com");
        Customer c2 = new Customer(2L, "Anna", "Nowak", "anna@test.com");
        assertNotEquals(c1, c2);
    }

    @Test
    @DisplayName("Set should not allow duplicate customers")
    void shouldNotAllowDuplicatesInSet() {
        Set<Customer> set = new HashSet<>();
        set.add(new Customer(1L, "Anna", "Nowak", "anna@test.com"));
        set.add(new Customer(1L, "Anna", "Nowak", "anna2@test.com"));
        assertEquals(1, set.size());
    }
}
