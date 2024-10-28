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
    assertEquals(18, testGrade.getScore(), "The grade is 18");
    assertEquals(testModule, testGrade.getModule(), "Module is CS001");
  }
}
