package uk.ac.rhul.cs2800.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.rhul.cs2800.exception.NoRegistrationException;

/**
 * StudentTest Class.
 */
public class StudentTest {
  private Student studentTestValue;
  private Module moduleTestValue;
  private Module moduleTestUnregisteredValue;
  private Grade gradeTestValue;

  /**
   * Sets up the test variables to use during all the tests.
   */
  @BeforeEach
  public void testVariables() {
    studentTestValue = new Student(1, "David", "John", "djohn", "djohn@hotmail.com");
    moduleTestValue = new Module("CS001", "Computer Science", true);
    moduleTestUnregisteredValue = new Module("CS999", "Software", true);
    gradeTestValue = new Grade(50, moduleTestValue);
  }

  // Test 1: check that addGrade adds the correct Grade to a registered Module.
  @Test
  public void addGradeTestRegistered() {
    studentTestValue.registerModule(moduleTestValue);
    studentTestValue.addGrade(moduleTestValue, gradeTestValue);
    assertEquals(50, studentTestValue.getGrade(moduleTestValue), "The grade is 50");

  }

  // Test 2: check if addGrade adds the Grade even if there is an unregistered module and if the
  // NoRegistrationException is thrown in the right circumstance.
  @Test
  public void addGradeTestUnregistered() {
    assertThrows(NoRegistrationException.class, () -> {
      studentTestValue.addGrade(moduleTestUnregisteredValue, gradeTestValue);
    });
  }

}
