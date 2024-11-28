package uk.ac.rhul.cs2800.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;



/**
 * Registration class which handles the registration of student along with their module.
 */
@Entity
public class Registration {
  @Id
  @GeneratedValue
  private Long id;

  @ManyToOne
  @JoinColumn(name = "student_id")

  private Student student;


  @ManyToOne
  @JoinColumn(name = "module_code")

  private Module module;

  /**
   * Default constructor for springboot.
   */
  public Registration() {}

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

