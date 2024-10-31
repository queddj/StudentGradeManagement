package uk.ac.rhul.cs2800.model;

/**
 * Grade class the handles the student grade for a certain module.
 */
public class Grade {
  private int score;
  private Module module;

  /**
   * Constructor for the Grade Class.
   *
   * @param score The actual grade.
   * @param module The module of that grade.
   */
  public Grade(int score, Module module) {
    this.score = score;
    this.module = module;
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
}
