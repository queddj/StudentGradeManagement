package uk.ac.rhul.cs2800.exception;

/**
 * NoRegistrationException class.
 */
public class NoRegistrationException extends Exception {
  /**
   * Constructor for NoRegistrationException if a special message is needed.
   */
  public NoRegistrationException(String errorMessage) {
    super(errorMessage);
  }

  /**
   * Constructor for NoGradeAvailableException with default message.
   */
  public NoRegistrationException() {
    super("Student is not registered for the requested module.");
  }
}
