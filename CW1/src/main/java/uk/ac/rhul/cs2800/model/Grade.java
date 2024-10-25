package uk.ac.rhul.cs2800.model;

/**
 * Grade class the handles the student grade for a certain module.
 */
public class Grade {
  private int score;
  private Module module;

  /**
   * Grade Constructor.
   */
  public Grade(int score, Module module) {
    this.score = score;
    this.module = module;
  }

  public int getScore() {
    return score;
  }

  public Module getModule() {
    return module;
  }
}
