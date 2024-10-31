package uk.ac.rhul.cs2800.model;

/**
 * Registration class which handles the registration of student along with their module.
 */
public class Registration {
  private Student student;
  private Module module;

  /**
   * Constructor for the Registration Class.
   *
   * @param student The student to be registered.
   * @param module The module to which the student is registered to.
   */
  public Registration(Student student, Module module) {
    this.student = student;
    this.module = module;
  }

  /**
   * Getter for the registered module.
   *
   * @return the registered module
   */
  Module getModule() {
    return module;
  }

  /**
   * Getter for the registered student.
   *
   * @return the registered student
   */
  public Student getStudent() {
    return student;
  }
}

