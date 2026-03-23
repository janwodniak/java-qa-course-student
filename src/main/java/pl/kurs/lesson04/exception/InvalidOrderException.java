package pl.kurs.lesson04.exception;

/**
 * LESSON 4 — Custom Exception: InvalidOrderException
 *
 * THEORY:
 * In Java there are two types of exceptions:
 * - Checked (extends Exception) — MUST be handled (try-catch or throws)
 * - Unchecked (extends RuntimeException) — do NOT have to be, but can be
 *
 * In modern Java, RuntimeException is used more frequently.
 * We create custom exceptions to precisely describe WHAT went wrong.
 *
 * EXAMPLE IMPLEMENTATION (reference solution):
 * This exception is fully implemented — stores the field name that failed validation.
 */
public class InvalidOrderException extends RuntimeException {

    private final String field;

    public InvalidOrderException(String message) {
        super(message);
        this.field = null;
    }

    public InvalidOrderException(String field, String message) {
        super(message);
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
