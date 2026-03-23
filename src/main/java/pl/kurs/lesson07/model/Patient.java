package pl.kurs.lesson07.model;

import java.util.Objects;

/**
 * LESSON 7 — Final Project: Patient
 *
 * A patient booking appointments.
 * This class is fully implemented.
 */
public class Patient {

    private final Long id;
    private final String firstName;
    private final String lastName;
    private final String pesel;

    public Patient(Long id, String firstName, String lastName, String pesel) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.pesel = pesel;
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

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getPesel() {
        return pesel;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Patient patient = (Patient) o;
        return Objects.equals(id, patient.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (PESEL: " + pesel + ")";
    }
}
