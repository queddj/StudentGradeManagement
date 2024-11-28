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

  private int score;

  @ManyToOne
  @JoinColumn(name = "student_id", nullable = false)
  private Student student;

  @OneToOne
  @JoinColumn(name = "module_code", nullable = false)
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
   */
  public Grade(int score, Module module, Student student) {
    this.score = score;
    this.module = module;
    this.student = student;
  }

  /**
   * Getter for score.
   *
   * @return the grade
   */
  public int getScore() {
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

  /*
   * Getter for student.
   * 
   */
  public Student getStudent() {
    return student;
  }
}
