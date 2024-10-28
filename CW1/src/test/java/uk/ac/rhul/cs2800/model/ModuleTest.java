package uk.ac.rhul.cs2800.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * ModuleTest Class.
 */
public class ModuleTest {
  @Test
  public void testModule() {
    String testCode = "CS001";
    String testName = "Computer Science";
    boolean testMNC = true;

    Module testModule = new Module(testCode, testName, testMNC);
    assertEquals(testCode, testModule.getCode(), "Code is CS001");
    assertEquals(testName, testModule.getName(), "Name is Computer Science");
    assertEquals(testMNC, testModule.getMnc(), "Mnc is true");
  }
}
