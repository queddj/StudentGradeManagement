package uk.ac.rhul.cs2800.exception;

/**
 * NoGradeAvailablException class: Exception thrown when no grade is available for the requested
 * module.
 */
public class NoGradeAvailableException extends Exception {
  /**
   * Constructor for NoGradeAvailableException with default message.
   */
  public NoGradeAvailableException() {
    super("No grade available for the requested module.");
  }
}
