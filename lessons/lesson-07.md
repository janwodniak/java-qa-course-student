# Lesson 7 — Final Project (No Hints!)

> Package: `pl.kurs.lesson07`

## Goal

Implement a complete medical appointment booking system (`AppointmentService`) — from scratch. **No hints in the code** — only the method signatures and test file.

## File to edit

- `src/main/java/pl/kurs/lesson07/AppointmentService.java`

## Pre-built files (read)

- `model/Doctor.java`
- `model/Patient.java`
- `model/Appointment.java`
- `model/AppointmentStatus.java`

## Test file (your ONLY source of truth)

- `src/test/java/pl/kurs/lesson07/AppointmentServiceTest.java`

---

## What you need to discover from the tests

1. How to validate input data (`null`, past dates)
2. How to check scheduling conflicts (doctor/patient busy within ±59 minutes)
3. How to manage status transitions (`SCHEDULED → CONFIRMED → COMPLETED`, cancellation)
4. How to search for appointments (by doctor, patient, upcoming)
5. How to handle non-existing IDs

## The only hint

**Scheduling conflict:** two appointments conflict if the time difference is less than 60 minutes. Use:
```java
Math.abs(ChronoUnit.MINUTES.between(dt1, dt2)) < 60
```
Only check appointments that are **NOT** cancelled.

## Helper method

You may find this helper useful:

```java
private Appointment findByIdOrThrow(Long id) {
    return findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Appointment not found with ID: " + id));
}
```

---

🧪 **Verify:** `mvn test -Dtest="pl.kurs.lesson07.*"`

---

## 🏆 Congratulations!

If all tests pass — you've completed the course!

```bash
mvn test
# Tests run: 149, Failures: 0, Errors: 0 ← GOAL!
```
