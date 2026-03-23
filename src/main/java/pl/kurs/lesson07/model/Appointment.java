package pl.kurs.lesson07.model;

import java.time.LocalDateTime;

/**
 * LESSON 7 — Final Project: Appointment
 *
 * A doctor's appointment. This class is fully implemented.
 */
public class Appointment {

    private static long idCounter = 0;

    private final Long id;
    private final Doctor doctor;
    private final Patient patient;
    private final LocalDateTime dateTime;
    private AppointmentStatus status;

    public Appointment(Doctor doctor, Patient patient, LocalDateTime dateTime) {
        this.id = ++idCounter;
        this.doctor = doctor;
        this.patient = patient;
        this.dateTime = dateTime;
        this.status = AppointmentStatus.SCHEDULED;
    }

    public Long getId() {
        return id;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Appointment{id=" + id + ", doctor=" + doctor.getFullName() +
                ", patient=" + patient.getFullName() +
                ", dateTime=" + dateTime + ", status=" + status + "}";
    }
}
