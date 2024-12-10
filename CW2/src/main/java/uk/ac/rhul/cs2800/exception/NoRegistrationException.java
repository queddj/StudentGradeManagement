package uk.ac.rhul.cs2800.exception;

/**
 * NoRegistrationException class: Exception thrown when a user attempts to access grades for an
 * unregistered module.
 */
public class NoRegistrationException extends Exception {
  /**
   * Constructor for NoGradeAvailableException with default message.
   */
  public NoRegistrationException() {
    super("User is trying to access grades for unregistered module.");
  }
}
