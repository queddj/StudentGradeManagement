package uk.ac.rhul.cs2800.model;

import org.junit.jupiter.api.Test;

public class StudentTest {

  // Test 1: check that getGrade is accessing the correct grade and outputting it
  @Test
  public void getGradeTest() {
    Student s = new Student(1, "David", "John", "djohn", "djohn@hotmail.com");
    Module m = new Module("CS001", "Computer Science", true);
  }

}
