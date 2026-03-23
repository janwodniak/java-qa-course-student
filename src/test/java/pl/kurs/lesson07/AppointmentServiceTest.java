package pl.kurs.lesson07;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import pl.kurs.lesson07.model.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * LESSON 7 — Final Project: AppointmentService Tests
 *
 * Your only source of truth — read the tests, understand the rules,
 * and implement AppointmentService so that ALL tests pass.
 *
 * Good luck!
 */
@DisplayName("Lesson 7 — AppointmentService (Final Project)")
class AppointmentServiceTest {

    private AppointmentService service;
    private Doctor drSmith;
    private Doctor drJones;
    private Patient patientAnna;
    private Patient patientJohn;
    private LocalDateTime tomorrow10;
    private LocalDateTime tomorrow11;
    private LocalDateTime tomorrow14;

    @BeforeEach
    void setUp() {
        service = new AppointmentService();
        drSmith = new Doctor(1L, "Adam", "Smith", "cardiologist");
        drJones = new Doctor(2L, "Eva", "Jones", "dermatologist");
        patientAnna = new Patient(1L, "Anna", "Wilson", "90010112345");
        patientJohn = new Patient(2L, "John", "Green", "85020254321");
        tomorrow10 = LocalDateTime.now().plusDays(1).withHour(10).withMinute(0).withSecond(0).withNano(0);
        tomorrow11 = LocalDateTime.now().plusDays(1).withHour(11).withMinute(0).withSecond(0).withNano(0);
        tomorrow14 = LocalDateTime.now().plusDays(1).withHour(14).withMinute(0).withSecond(0).withNano(0);
    }

    // ─── SCHEDULING ─────────────────────────────────────────────────

    @Nested
    @DisplayName("scheduleAppointment()")
    class Schedule {

        @Test
        @DisplayName("should schedule an appointment and return Appointment")
        void shouldScheduleAppointment() {
            Appointment appointment = service.scheduleAppointment(drSmith, patientAnna, tomorrow10);

            assertAll("new appointment",
                    () -> assertNotNull(appointment),
                    () -> assertNotNull(appointment.getId()),
                    () -> assertEquals(drSmith, appointment.getDoctor()),
                    () -> assertEquals(patientAnna, appointment.getPatient()),
                    () -> assertEquals(tomorrow10, appointment.getDateTime()),
                    () -> assertEquals(AppointmentStatus.SCHEDULED, appointment.getStatus())
            );
        }

        @Test
        @DisplayName("should add appointment to the list")
        void shouldAddToList() {
            service.scheduleAppointment(drSmith, patientAnna, tomorrow10);
            assertEquals(1, service.getAllAppointments().size());
        }

        @Test
        @DisplayName("null doctor → IllegalArgumentException")
        void shouldThrowForNullDoctor() {
            assertThrows(IllegalArgumentException.class,
                    () -> service.scheduleAppointment(null, patientAnna, tomorrow10));
        }

        @Test
        @DisplayName("null patient → IllegalArgumentException")
        void shouldThrowForNullPatient() {
            assertThrows(IllegalArgumentException.class,
                    () -> service.scheduleAppointment(drSmith, null, tomorrow10));
        }

        @Test
        @DisplayName("null dateTime → IllegalArgumentException")
        void shouldThrowForNullDateTime() {
            assertThrows(IllegalArgumentException.class,
                    () -> service.scheduleAppointment(drSmith, patientAnna, null));
        }

        @Test
        @DisplayName("past date → IllegalArgumentException")
        void shouldThrowForPastDate() {
            LocalDateTime yesterday = LocalDateTime.now().minusDays(1);
            assertThrows(IllegalArgumentException.class,
                    () -> service.scheduleAppointment(drSmith, patientAnna, yesterday));
        }

        @Test
        @DisplayName("doctor busy at the same time → IllegalStateException")
        void shouldThrowWhenDoctorBusy() {
            service.scheduleAppointment(drSmith, patientAnna, tomorrow10);

            // Different patient, same doctor, same time
            assertThrows(IllegalStateException.class,
                    () -> service.scheduleAppointment(drSmith, patientJohn, tomorrow10));
        }

        @Test
        @DisplayName("doctor busy at nearby time (30 min later) → IllegalStateException")
        void shouldThrowWhenDoctorBusyNearby() {
            service.scheduleAppointment(drSmith, patientAnna, tomorrow10);

            // 30 min later — too close (appointments last one hour)
            LocalDateTime tomorrow10_30 = tomorrow10.plusMinutes(30);
            assertThrows(IllegalStateException.class,
                    () -> service.scheduleAppointment(drSmith, patientJohn, tomorrow10_30));
        }

        @Test
        @DisplayName("doctor available one hour later → OK")
        void shouldAllowDoctorOneHourLater() {
            service.scheduleAppointment(drSmith, patientAnna, tomorrow10);

            // One hour later — OK
            assertDoesNotThrow(
                    () -> service.scheduleAppointment(drSmith, patientJohn, tomorrow11));
        }

        @Test
        @DisplayName("patient busy at the same time → IllegalStateException")
        void shouldThrowWhenPatientBusy() {
            service.scheduleAppointment(drSmith, patientAnna, tomorrow10);

            // Same patient, different doctor, same time
            assertThrows(IllegalStateException.class,
                    () -> service.scheduleAppointment(drJones, patientAnna, tomorrow10));
        }

        @Test
        @DisplayName("patient available with different doctor at different time → OK")
        void shouldAllowPatientDifferentTime() {
            service.scheduleAppointment(drSmith, patientAnna, tomorrow10);

            assertDoesNotThrow(
                    () -> service.scheduleAppointment(drJones, patientAnna, tomorrow14));
        }

        @Test
        @DisplayName("cancelled appointment should not block the time slot")
        void cancelledAppointmentShouldNotBlock() {
            Appointment apt = service.scheduleAppointment(drSmith, patientAnna, tomorrow10);
            service.cancelAppointment(apt.getId());

            // The same time slot should be free
            assertDoesNotThrow(
                    () -> service.scheduleAppointment(drSmith, patientJohn, tomorrow10));
        }
    }

    // ─── CONFIRMING ─────────────────────────────────────────────────

    @Nested
    @DisplayName("confirmAppointment()")
    class Confirm {

        @Test
        @DisplayName("should confirm appointment SCHEDULED → CONFIRMED")
        void shouldConfirm() {
            Appointment apt = service.scheduleAppointment(drSmith, patientAnna, tomorrow10);
            service.confirmAppointment(apt.getId());

            assertEquals(AppointmentStatus.CONFIRMED, apt.getStatus());
        }

        @Test
        @DisplayName("cannot confirm an already confirmed appointment")
        void shouldThrowWhenAlreadyConfirmed() {
            Appointment apt = service.scheduleAppointment(drSmith, patientAnna, tomorrow10);
            service.confirmAppointment(apt.getId());

            assertThrows(IllegalStateException.class,
                    () -> service.confirmAppointment(apt.getId()));
        }

        @Test
        @DisplayName("cannot confirm a cancelled appointment")
        void shouldThrowWhenCancelled() {
            Appointment apt = service.scheduleAppointment(drSmith, patientAnna, tomorrow10);
            service.cancelAppointment(apt.getId());

            assertThrows(IllegalStateException.class,
                    () -> service.confirmAppointment(apt.getId()));
        }

        @Test
        @DisplayName("non-existing ID → IllegalArgumentException")
        void shouldThrowForUnknownId() {
            assertThrows(IllegalArgumentException.class,
                    () -> service.confirmAppointment(999L));
        }
    }

    // ─── CANCELLING ─────────────────────────────────────────────────

    @Nested
    @DisplayName("cancelAppointment()")
    class Cancel {

        @Test
        @DisplayName("cancelling a SCHEDULED appointment")
        void shouldCancelScheduled() {
            Appointment apt = service.scheduleAppointment(drSmith, patientAnna, tomorrow10);
            service.cancelAppointment(apt.getId());

            assertEquals(AppointmentStatus.CANCELLED, apt.getStatus());
        }

        @Test
        @DisplayName("cancelling a CONFIRMED appointment")
        void shouldCancelConfirmed() {
            Appointment apt = service.scheduleAppointment(drSmith, patientAnna, tomorrow10);
            service.confirmAppointment(apt.getId());
            service.cancelAppointment(apt.getId());

            assertEquals(AppointmentStatus.CANCELLED, apt.getStatus());
        }

        @Test
        @DisplayName("cannot cancel a completed appointment")
        void shouldNotCancelCompleted() {
            Appointment apt = service.scheduleAppointment(drSmith, patientAnna, tomorrow10);
            service.confirmAppointment(apt.getId());
            service.completeAppointment(apt.getId());

            assertThrows(IllegalStateException.class,
                    () -> service.cancelAppointment(apt.getId()));
        }

        @Test
        @DisplayName("non-existing ID → IllegalArgumentException")
        void shouldThrowForUnknownId() {
            assertThrows(IllegalArgumentException.class,
                    () -> service.cancelAppointment(999L));
        }
    }

    // ─── COMPLETING ─────────────────────────────────────────────────

    @Nested
    @DisplayName("completeAppointment()")
    class Complete {

        @Test
        @DisplayName("completing appointment CONFIRMED → COMPLETED")
        void shouldComplete() {
            Appointment apt = service.scheduleAppointment(drSmith, patientAnna, tomorrow10);
            service.confirmAppointment(apt.getId());
            service.completeAppointment(apt.getId());

            assertEquals(AppointmentStatus.COMPLETED, apt.getStatus());
        }

        @Test
        @DisplayName("cannot complete a SCHEDULED (unconfirmed) appointment")
        void shouldNotCompleteScheduled() {
            Appointment apt = service.scheduleAppointment(drSmith, patientAnna, tomorrow10);

            assertThrows(IllegalStateException.class,
                    () -> service.completeAppointment(apt.getId()));
        }

        @Test
        @DisplayName("non-existing ID → IllegalArgumentException")
        void shouldThrowForUnknownId() {
            assertThrows(IllegalArgumentException.class,
                    () -> service.completeAppointment(999L));
        }
    }

    // ─── SEARCHING ──────────────────────────────────────────────────

    @Nested
    @DisplayName("Searching appointments")
    class Search {

        @Test
        @DisplayName("findById — found")
        void shouldFindById() {
            Appointment apt = service.scheduleAppointment(drSmith, patientAnna, tomorrow10);
            Optional<Appointment> found = service.findById(apt.getId());

            assertThat(found).isPresent().hasValue(apt);
        }

        @Test
        @DisplayName("findById — not found")
        void shouldReturnEmptyForUnknownId() {
            assertThat(service.findById(999L)).isEmpty();
        }

        @Test
        @DisplayName("getAppointmentsByDoctor — appointments for a specific doctor")
        void shouldFindByDoctor() {
            service.scheduleAppointment(drSmith, patientAnna, tomorrow10);
            service.scheduleAppointment(drSmith, patientJohn, tomorrow11);
            service.scheduleAppointment(drJones, patientAnna, tomorrow14);

            List<Appointment> result = service.getAppointmentsByDoctor(drSmith);
            assertThat(result).hasSize(2);
        }

        @Test
        @DisplayName("getAppointmentsByPatient — appointments for a specific patient")
        void shouldFindByPatient() {
            service.scheduleAppointment(drSmith, patientAnna, tomorrow10);
            service.scheduleAppointment(drJones, patientAnna, tomorrow14);
            service.scheduleAppointment(drSmith, patientJohn, tomorrow11);

            List<Appointment> result = service.getAppointmentsByPatient(patientAnna);
            assertThat(result).hasSize(2);
        }

        @Test
        @DisplayName("getUpcomingAppointments — excludes cancelled and completed")
        void shouldReturnOnlyUpcoming() {
            Appointment a1 = service.scheduleAppointment(drSmith, patientAnna, tomorrow10);
            service.scheduleAppointment(drSmith, patientJohn, tomorrow11);
            Appointment a3 = service.scheduleAppointment(drJones, patientJohn, tomorrow14);

            service.cancelAppointment(a1.getId());
            service.confirmAppointment(a3.getId());
            service.completeAppointment(a3.getId());

            List<Appointment> upcoming = service.getUpcomingAppointments();
            assertThat(upcoming).hasSize(1); // only tomorrow11
        }
    }
}
