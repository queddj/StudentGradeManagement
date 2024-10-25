package uk.ac.rhul.cs2800.exception;

/**
 * NoGradeAvailablException class.
 */
public class NoGradeAvailableException extends Exception {

  /**
   * Constructor for NoGradeAvailableException if a special message is needed.
   */
  public NoGradeAvailableException(String errorMessage) {
    super(errorMessage);
  }

  /**
   * Constructor for NoGradeAvailableException with default message.
   */
  public NoGradeAvailableException() {
    super("No grade available for the requested module.");
  }
}
