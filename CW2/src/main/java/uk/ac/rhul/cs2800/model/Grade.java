package uk.ac.rhul.cs2800.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;



/**
 * Grade class the handles the student grade for a certain module.
 */
@Entity
public class Grade {
  @Id
  @GeneratedValue
  private Long id;

  private Integer score;

  @ManyToOne
  @JoinColumn(name = "student_id")
  private Student student;

  @OneToOne
  @JoinColumn(name = "module_code")
  private Module module;

  /**
   * Default constructor for spring boot.
   */
  public Grade() {}

  /**
   * Constructor for the Grade Class.
   *
   * @param score The actual grade.
   * @param module The module of that grade.
   * @param student The student who received the grade.
   */
  public Grade(Integer score, Module module, Student student) {
    this.score = score;
    this.module = module;
    this.student = student;
  }

  /**
   * Getter for score.
   *
   * @return the grade
   */
  public Integer getScore() {
    return score;
  }

  /**
   * Getter for module.
   *
   * @return the module of that grade.
   */
  public Module getModule() {
    return module;
  }

  /**
   * Setter for module.
   *
   * @param module The module to be set
   */
  public void setModule(Module module) {
    this.module = module;
  }

  /**
   * Getter for student.
   *
   * @return the student associated with the grade
   */
  public Student getStudent() {
    return student;
  }

  /**
   * Setter for student.
   *
   * @param student the student to set
   */
  public void setStudent(Student student) {
    this.student = student;
  }

  /**
   * Setter for score.
   *
   * @param score the score to set
   */
  public void setScore(Integer score) {
    this.score = score;
  }

  /**
   * Getter for Id.
   *
   * @return the grade ID
   */
  public Long getId() {
    return id;
  }
}
