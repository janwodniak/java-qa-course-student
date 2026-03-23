package pl.kurs.lesson07;

import pl.kurs.lesson07.model.*;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * LESSON 7 — Final Project: AppointmentService
 *
 * Medical appointment booking system.
 *
 * NO HINTS — only the interface (methods) and tests.
 * Read the tests in AppointmentServiceTest.java and implement the entire service.
 *
 * Business rules (derived from tests):
 * 1. Cannot book an appointment in the past
 * 2. A doctor cannot have two appointments at the same time (±59 minutes)
 * 3. A patient cannot have two appointments at the same time (±59 minutes)
 * 4. doctor, patient, dateTime cannot be null
 * 5. Only SCHEDULED or CONFIRMED appointments can be cancelled
 * 6. Only SCHEDULED appointments can be confirmed
 * 7. Only CONFIRMED appointments can be marked as COMPLETED
 *
 * YOUR TASK: Implement all methods below.
 * Read the tests in AppointmentServiceTest.java — they are your ONLY guide.
 */
public class AppointmentService {

    private final List<Appointment> appointments = new ArrayList<>();

    /**
     * Schedules a new appointment.
     * Validation + conflict checking + adding to the list.
     *
     * @throws IllegalArgumentException if data is null or date is in the past
     * @throws IllegalStateException if there is a scheduling conflict
     */
    public Appointment scheduleAppointment(Doctor doctor, Patient patient, LocalDateTime dateTime) {
        // TODO: Implement this method
        // 1. Validate inputs (null checks, past date check)
        // 2. Check for doctor scheduling conflicts
        // 3. Check for patient scheduling conflicts
        // 4. Create appointment, add to list, return it
        return null;
    }

    /**
     * Confirms an appointment (SCHEDULED → CONFIRMED).
     *
     * @throws IllegalStateException if the appointment is not SCHEDULED
     */
    public void confirmAppointment(Long appointmentId) {
        // TODO: Implement this method
        // SCHEDULED → CONFIRMED
    }

    /**
     * Cancels an appointment (SCHEDULED/CONFIRMED → CANCELLED).
     *
     * @throws IllegalStateException if the appointment is COMPLETED or already CANCELLED
     */
    public void cancelAppointment(Long appointmentId) {
        // TODO: Implement this method
        // SCHEDULED/CONFIRMED → CANCELLED
    }

    /**
     * Marks an appointment as completed (CONFIRMED → COMPLETED).
     *
     * @throws IllegalStateException if the appointment is not CONFIRMED
     */
    public void completeAppointment(Long appointmentId) {
        // TODO: Implement this method
        // CONFIRMED → COMPLETED
    }

    /**
     * Finds an appointment by ID.
     */
    public Optional<Appointment> findById(Long id) {
        // TODO: Implement this method
        return Optional.empty();
    }

    /**
     * Returns appointments for a given doctor.
     */
    public List<Appointment> getAppointmentsByDoctor(Doctor doctor) {
        // TODO: Implement this method
        return new ArrayList<>();
    }

    /**
     * Returns appointments for a given patient.
     */
    public List<Appointment> getAppointmentsByPatient(Patient patient) {
        // TODO: Implement this method
        return new ArrayList<>();
    }

    /**
     * Returns upcoming appointments (in the future, not cancelled, not completed).
     */
    public List<Appointment> getUpcomingAppointments() {
        // TODO: Implement this method
        return new ArrayList<>();
    }

    /**
     * Returns all appointments.
     */
    public List<Appointment> getAllAppointments() {
        return Collections.unmodifiableList(appointments);
    }

    // TODO: You may want to create a helper method:
    // private Appointment findByIdOrThrow(Long id) { ... }
}
