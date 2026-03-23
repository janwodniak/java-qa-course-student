package pl.kurs.lesson07.model;

import java.util.Objects;

/**
 * LESSON 7 — Final Project: Doctor
 *
 * A doctor conducting appointments.
 * This class is fully implemented.
 */
public class Doctor {

    private final Long id;
    private final String firstName;
    private final String lastName;
    private final String specialization;

    public Doctor(Long id, String firstName, String lastName, String specialization) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.specialization = specialization;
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

    public String getSpecialization() {
        return specialization;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Doctor doctor = (Doctor) o;
        return Objects.equals(id, doctor.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Dr " + firstName + " " + lastName + " (" + specialization + ")";
    }
}
