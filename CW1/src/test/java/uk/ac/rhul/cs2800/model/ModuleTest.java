package uk.ac.rhul.cs2800.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
<<<<<<< HEAD
 * ModuleTest Class.
=======
 * ModuleTest Class. Tests if modules are initialised correctly and the getters for each work.
>>>>>>> CW1
 */
public class ModuleTest {
  @Test
  public void testModule() {
    String testCode = "CS001";
    String testName = "Computer Science";
    boolean testMnc = true;

    Module testModule = new Module(testCode, testName, testMnc);
    assertEquals(testCode, testModule.getCode(), "Code is CS001");
    assertEquals(testName, testModule.getName(), "Name is Computer Science");
    assertEquals(testMnc, testModule.getMnc(), "Mnc is true");
  }
}
