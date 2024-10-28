package uk.ac.rhul.cs2800.model;

import java.util.ArrayList;
import java.util.List;
import uk.ac.rhul.cs2800.exception.NoGradeAvailableException;
import uk.ac.rhul.cs2800.exception.NoRegistrationException;

/**
 * Student Class which stores the details of the student.
 */
public class Student {
  private long id;
  private String firstName;
  private String lastName;
  private String username;
  private String email;
  private List<Grade> grades;
  private List<Module> modules;

  /**
   * Constructor for Student Class.
   */
  public Student(long id, String firstName, String lastName, String username, String email) {
    this.id = id;
    this.firstName = firstName;
    this.lastName = lastName;
    this.username = username;
    this.email = email;
    this.grades = new ArrayList<>();
    this.modules = new ArrayList<>();
  }

  /**
   * computeAverage Method.
   */
  public Float computeAverage() throws NoRegistrationException, NoGradeAvailableException {
    List<Grade> computeGrades = new ArrayList<>();
    List<Module> modulesWithoutGrades = new ArrayList<>();
    for (Module module : modules) {
      boolean hasGrade = false;
      for (Grade grade : grades) {
        if (grade.getModule().equals(module)) {
          computeGrades.add(grade);
          hasGrade = true;
          break;
        }
      }
      if (!hasGrade) {
        modulesWithoutGrades.add(module);
      }
    }
    if (!modulesWithoutGrades.isEmpty()) {
      throw new NoGradeAvailableException(
          "No grades available for the registered modules" + modulesWithoutGrades);
    }
    int totalScore = 0;
    for (Grade grade : computeGrades) {
      totalScore += grade.getScore();
    }
    return (float) totalScore / computeGrades.size();

  }

  /**
   * addGrade Method.
   * 
   */
  public void addGrade(Module module, Grade grade) throws NoRegistrationException {
    if (modules.contains(module)) {
      grades.add(grade);
    } else {
      throw new NoRegistrationException();
    }
  }

  /**
   * getGrade Method.
   */
  public Grade getGrade(Module module) throws NoRegistrationException, NoGradeAvailableException {
    if (!modules.contains(module)) {
      throw new NoRegistrationException();
    }

    for (Grade grade : grades) {
      if (grade.getModule().equals(module)) {
        return grade;
      }
    }

    throw new NoGradeAvailableException();
  }

  /**
   * registerModule Method.
   */
  public void registerModule(Module mod) {
    modules.add(mod);
  }
}
