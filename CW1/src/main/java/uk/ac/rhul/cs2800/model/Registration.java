package uk.ac.rhul.cs2800.model;

/**
 * Registration class which handles the registration of student along with their module.
 */
public class Registration {
  private Student student;
  private Module module;

  /**
   * Constructor for Registration Class.
   */
  public Registration(Student student, Module module) {
    this.student = student;
    this.module = module;
  }

  public Module getModule() {
    return module;
  }

  public Student getStudent() {
    return student;
  }

  public void setModule(Module module) {
    this.module = module;
  }

  public void setStudent() {
    this.student = student;
  }
}

