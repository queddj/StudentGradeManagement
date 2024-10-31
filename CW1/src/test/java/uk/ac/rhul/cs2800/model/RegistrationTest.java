package uk.ac.rhul.cs2800.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * RegsitrationTest Class.
 */
public class RegistrationTest {
  @Test
  public void testRegistrationConstructor() {
    Student testStudent = new Student(1, "David", "John", "djohn", "djohn@hotmail.com");
    Module testModule = new Module("CS001", "Computer Science", true);
    Registration testRegistration = new Registration(testStudent, testModule);
    assertEquals(testStudent, testRegistration.getStudent(), "Student");
    assertEquals(testModule, testRegistration.getModule(), "Module");
  }
}
