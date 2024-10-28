package uk.ac.rhul.cs2800.model;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.rhul.cs2800.exception.NoGradeAvailableException;
import uk.ac.rhul.cs2800.exception.NoRegistrationException;


/**
 * StudentTest Class.
 */
public class StudentTest {
  private Student studentTestValue;
  private Module moduleTestValue;
  private Module moduleTestUnregisteredValue;
  private Grade grade1TestValue;
  private Grade grade2TestValue;
  private Grade grade3TestValue;

  /**
   * Sets up the test variables to use during all the tests.
   */
  @BeforeEach
  public void testVariables() {
    studentTestValue = new Student(1, "David", "John", "djohn", "djohn@hotmail.com");
    moduleTestValue = new Module("CS001", "Computer Science", true);
    moduleTestUnregisteredValue = new Module("CS999", "Software", true);
    grade1TestValue = new Grade(50, moduleTestValue);
    grade2TestValue = new Grade(60, moduleTestValue);
    grade3TestValue = new Grade(70, moduleTestValue);
  }

  // Test 1: check that addGrade adds the correct Grade to a registered Module.
  @Test
  public void testAddGradeTestRegistered()
      throws NoRegistrationException, NoGradeAvailableException {
    studentTestValue.registerModule(moduleTestValue);
    studentTestValue.addGrade(moduleTestValue, grade1TestValue);
    assertEquals(50, studentTestValue.getGrade(moduleTestValue).getScore(), "The grade is 50");

  }

  // Test 2: check if addGrade adds the Grade even if there is an unregistered module and if the
  // NoRegistrationException is thrown in the right circumstance.
  @Test
  public void testAddGradeTestUnregistered() {
    assertThrows(NoRegistrationException.class, () -> {
      studentTestValue.addGrade(moduleTestUnregisteredValue, grade1TestValue);
    });
  }

  // Test 3: checks if getGrade works when there is a registered module and an assigned grade.
  @Test
  public void testGetGradeRegisteredAndAssigned()
      throws NoRegistrationException, NoGradeAvailableException {
    studentTestValue.registerModule(moduleTestValue);
    studentTestValue.addGrade(moduleTestValue, grade1TestValue);
    Grade assignedGrade = studentTestValue.getGrade(moduleTestValue);
    assertEquals(50, assignedGrade.getScore(), "The grade is 50");

  }

  // Test 4: check if getGrade works when there is a registered module but no assigned grade.Ensure
  // NoGradeAvaiableException is thrown.
  @Test
  public void testGetGradeRegisteredModuleNoAssigned()
      throws NoRegistrationException, NoGradeAvailableException {
    studentTestValue.registerModule(moduleTestValue);
    assertThrows(NoGradeAvailableException.class, () -> {
      studentTestValue.getGrade(moduleTestValue);
    });
  }

  // Test 5: check if getGrade works when there is an unregistered module. Ensure
  // NoRegistrationException is thrown.
  @Test
  public void testGetGradeUnregisteredModule() {
    assertThrows(NoRegistrationException.class, () -> {
      studentTestValue.getGrade(moduleTestUnregisteredValue);
    });
  }

  // Test 6: checks if average is working with grades of 50, 60, 70.
  @Test
  public void testComputeAverage() throws NoRegistrationException, NoGradeAvailableException {
    studentTestValue.registerModule(moduleTestValue);
    studentTestValue.addGrade(moduleTestValue, grade1TestValue);
    studentTestValue.addGrade(moduleTestValue, grade2TestValue);
    studentTestValue.addGrade(moduleTestValue, grade3TestValue);
    assertEquals(60, studentTestValue.computeAverage());
  }

  // Test 7: checks if grades are computed even if they are from different registered modules.
  @Test
  public void testComputeAverageDifferentModules()
      throws NoRegistrationException, NoGradeAvailableException {
    studentTestValue.registerModule(moduleTestValue);
    studentTestValue.registerModule(moduleTestUnregisteredValue);
    studentTestValue.addGrade(moduleTestValue, grade1TestValue);
    studentTestValue.addGrade(moduleTestValue, grade2TestValue);
    studentTestValue.addGrade(moduleTestUnregisteredValue, grade2TestValue);
    studentTestValue.addGrade(moduleTestUnregisteredValue, grade3TestValue);
    assertEquals(60, studentTestValue.computeAverage(), "The average is 60");
  }

  // Test 8: checks if grades are computed if the modules are not registered. Ensure
  // NoRegistrationException is thrown.
  @Test
  public void testComputeAverageUnregisteredModules() throws NoRegistrationException {
    assertThrows(NoRegistrationException.class, () -> {
      studentTestValue.computeAverage();
    });
  }

  // Test 9: checks if grades are computed if there are no grades available. Ensure
  // NoGradeAvailableException is thrown.
  @Test
  public void testComputeAverageNoGrades() throws NoRegistrationException {
    studentTestValue.registerModule(moduleTestValue);
    assertThrows(NoGradeAvailableException.class, () -> {
      studentTestValue.computeAverage();
    });
  }

  // Test 10: checks if unregistered modules are ignored when calculating average.
  // @Test
  // public void testComputeAverageSomeUnregisteredModules()
  // throws NoRegistrationException, NoGradeAvailableException {
  // studentTestValue.registerModule(moduleTestValue);
  // studentTestValue.addGrade(moduleTestValue, grade1TestValue);
  // studentTestValue.grades.add(new Grade(18, moduleTestUnregisteredValue));
  // assertEquals(50, studentTestValue.computeAverage(),
  // "The average should consider only registered module grades.");
  // }
}
