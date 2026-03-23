package pl.kurs.lesson01.model;

import java.util.Objects;

/**
 * LESSON 1 — Domain Model: Customer
 *
 * Represents a store customer.
 *
 * THEORY:
 * - A class with multiple fields — some can change (email), others cannot (id).
 * - final on fields = immutability — safer code.
 *
 * YOUR TASK: Implement the methods marked with // TODO below.
 * Read the tests in CustomerTest.java to understand expected behavior.
 */
public class Customer {

    private final Long id;
    private final String firstName;
    private final String lastName;
    private String email;

    public Customer(Long id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Returns full name, e.g. "Anna Nowak".
     */
    public String getFullName() {
        // TODO: Implement this method
        // Return firstName + " " + lastName
        return null;
    }

    /**
     * Two customers are equal if they have the same id.
     */
    // TODO: Implement equals() and hashCode()
    // Two customers are equal if they have the same id.
    // Hint: use Objects.equals(id, other.id) and Objects.hash(id)

    @Override
    public String toString() {
        return "Customer{id=" + id + ", name='" + firstName + " " + lastName + "', email='" + email + "'}";
    }
}
