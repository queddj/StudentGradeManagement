package uk.ac.rhul.cs2800.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class StudentTest {

  // Test 1: check that addGrade adds the correct Grade to a registered Module.
  @Test
  public void addGradeTest() {
    Student sTest = new Student(1, "David", "John", "djohn", "djohn@hotmail.com");
    Module mTest = new Module("CS001", "Computer Science", true);
    Grade gTest = new Grade(85, mTest);
    sTest.registerModule(mTest);
    sTest.addGrade(mTest, gTest);
    assertEquals(85, sTest.getGrade(mTest), "The grade is 85");

  }

}
