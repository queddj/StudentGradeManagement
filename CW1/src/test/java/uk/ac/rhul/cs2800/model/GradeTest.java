package uk.ac.rhul.cs2800.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * GradeTest Class.
 */
public class GradeTest {
  @Test
  public void testRegistrationConstructor() {
    Module testModule = new Module("CS001", "Computer Science", true);
    Grade gradeTest = new Grade(50, testModule);
    assertEquals(testModule, gradeTest.getModule(), "CS001");
    assertEquals(50, gradeTest.getScore(), "The grade is 50");
  }

}
