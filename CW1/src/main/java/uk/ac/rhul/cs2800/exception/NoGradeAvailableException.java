package uk.ac.rhul.cs2800.exception;

/**
 * NoGradeAvailableException class.
 */
public class NoGradeAvailableException extends Exception {

  /**
   * Constructor for NoGradeAvailableException with default message.
   */
  public NoGradeAvailableException() {
    super("No grade available for the requested module.");
  }
}
