package uk.ac.rhul.cs2800.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * GradeTest Class.
 */
public class GradeTest {
  @Test
  public void testGrade() {
    Module testModule = new Module("CS001", "Computer Science", true);
    Grade testGrade = new Grade(18, testModule);
    assertEquals(85, testGrade.getScore(), "The grade is 75");
    assertEquals(testModule, testGrade.getModule(), "Module is CS001");
  }
}
