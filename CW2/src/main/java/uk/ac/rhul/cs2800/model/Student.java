package uk.ac.rhul.cs2800.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;
import uk.ac.rhul.cs2800.exception.NoGradeAvailableException;
import uk.ac.rhul.cs2800.exception.NoRegistrationException;

/**
 * Student Class which stores the details of the student.
 */
@Entity
public class Student {
  @Id
  @GeneratedValue
  private Long id;
  private String firstName;
  private String lastName;
  private String username;
  private String email;
  @OneToMany(mappedBy = "student")
  List<Grade> grades;
  @OneToMany
  private List<Module> modules;

  /**
   * Default constructor for spring-boot.
   */
  public Student() {}

  /**
   * Constructor for Student Class.
   */
  public Student(Long id, String firstName, String lastName, String username, String email) {
    this.id = id;
    this.firstName = firstName;
    this.lastName = lastName;
    this.username = username;
    this.email = email;
    this.grades = new ArrayList<>();
    this.modules = new ArrayList<>();
  }

  /*
   * Getter for id.
   *
   * @return the id of the student.
   */
  public Long getId() {
    return id;
  }

  /*
   * Getter for firstName.
   *
   * @return the first name of the student.
   */
  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  /*
   * Getter for lastName.
   *
   * @return the last name of the student.
   */
  public String getLastName() {
    return lastName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  /**
   * Getter for username.
   *
   * @return the username of the student.
   */
  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  /*
   * Getter for email.
   *
   * @return the email of the student.
   */
  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  /**
   * Computes the average of the grades.
   *
   * @return the average grade as a Float.
   * @throws NoRegistrationException if no modules are registered.
   * @throws NoGradeAvailableException if there are no grades available.
   */
  public Float computeAverage() throws NoRegistrationException, NoGradeAvailableException {
    if (modules.isEmpty()) {
      throw new NoRegistrationException();
    }
    if (grades.isEmpty()) {
      throw new NoGradeAvailableException();
    }
    float totalScore = 0;
    int count = 0;
    for (Grade grade : grades) {
      totalScore += grade.getScore();
      count++;
    }
    return totalScore / count;
  }

  /**
   * Adds grade for registered module.
   *
   * @param module The module where grade is added to.
   * @param grade The grade to be added.
   * @throws NoRegistrationException if no modules are registered. >>>>>>> CW1
   */
  public void addGrade(Module module, Grade grade) throws NoRegistrationException {
    if (modules.contains(module)) {
      grades.add(grade);
    } else {
      throw new NoRegistrationException();
    }
  }

  /**
   * Gets the grade for a specified module.
   *
   * @param module The module where grade is taken from
   * @return grade for the module
   * @throws NoRegistrationException if no modules are registered.
   * @throws NoGradeAvailableException if there are no grades available.
   */
  public Grade getGrade(Module module) throws NoRegistrationException, NoGradeAvailableException {
    if (!modules.contains(module)) {
      throw new NoRegistrationException();
    }

    for (Grade grade : grades) {
      return grade;
    }

    throw new NoGradeAvailableException();
  }

  /**
   * Registers the module.
   *
   * @param module The module to be registered.
   */
  public void registerModule(Module module) {
    modules.add(module);
  }
}
