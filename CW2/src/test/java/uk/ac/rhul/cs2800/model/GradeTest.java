package uk.ac.rhul.cs2800.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * GradeTest Class. Tests if getters are working.
 */
public class GradeTest {
  @Test
  public void testGrade() {
    Student studentTestValue = new Student(1L, "David", "John", "djohn", "djohn@hotmail.com");
    Module testModule = new Module("CS001", "Computer Science", true);
    Grade gradeTest = new Grade(50, testModule, studentTestValue);
    assertEquals(testModule, gradeTest.getModule(), "CS001");
    assertEquals(50, gradeTest.getScore(), "The grade is 50");
  }

}
