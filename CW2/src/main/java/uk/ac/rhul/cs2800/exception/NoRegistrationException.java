package uk.ac.rhul.cs2800.exception;

/**
 * NoRegistrationException class.
 */
public class NoRegistrationException extends Exception {
  /**
   * Constructor for NoGradeAvailableException with default message.
   */
  public NoRegistrationException() {
    super("User is trying to access grades for unregistered module.");
  }
}
