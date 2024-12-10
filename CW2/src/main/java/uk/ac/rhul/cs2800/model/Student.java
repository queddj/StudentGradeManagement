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
  @OneToMany(mappedBy = "student")
  private List<Registration> registrations;

  /**
   * Default constructor for spring-boot.
   */
  public Student() {}


  /**
   * Constructor to initialise a student with their details.
   *
   * @param id The unique ID of the student.
   * @param firstName The student's first name.
   * @param lastName The student's last name.
   * @param username The student's username.
   * @param email The student's email address.
   */
  Student(Long id, String firstName, String lastName, String username, String email) {
    this.id = id;
    this.firstName = firstName;
    this.lastName = lastName;
    this.username = username;
    this.email = email;
    this.grades = new ArrayList<>();
    this.registrations = new ArrayList<>();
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

  /**
   * Setter for username.
   */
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
   * Gets the grade for a specified module.
   *
   * @param module The module where grade is taken from
   * @return grade for the module
   * @throws NoGradeAvailableException if there are no grades available.
   */
  public Grade getGrade(Module module) throws NoGradeAvailableException {
    for (Grade grade : grades) {
      // if (grade.getModule().equals(module)) {
      return grade;
      // }
    }
    throw new NoGradeAvailableException();
  }

  /**
   * Getter for Registrations.
   */
  public List<Registration> getRegistration() {
    return registrations;
  }

  /**
   * Setter for Registrations.
   */
  public void setRegistration(List<Registration> registrations) {
    this.registrations = registrations;
  }

  /**
   * Computes the average of the grades.
   *
   * @return the average grade as a Float.
   * @throws NoGradeAvailableException if there are no grades available.
   */
  public Float computeAverage() throws NoGradeAvailableException {
    if (grades.isEmpty()) {
      throw new NoGradeAvailableException();
    }
    float totalScore = 0;
    for (Grade grade : grades) {
      totalScore += grade.getScore();
    }
    return totalScore / grades.size();
  }

  /**
   * Adds grade for registered module.
   *
   * @param grade The grade to be added.
   * @throws NoRegistrationException if no modules are registered. >>>>>>> CW1
   */
  public void addGrade(Grade grade) throws NoRegistrationException {
    Module module = grade.getModule();
    boolean isRegistered = false;
    for (Registration registration : registrations) {
      if (registration.getModule().equals(module)) {
        isRegistered = true;
        break;
      }
    }

    if (isRegistered) {
      grades.add(grade);
    } else {
      throw new NoRegistrationException();
    }

  }


  /**
   * Registers the module.
   *
   * @param module The module to be registered.
   */
  public void registerModule(Module module) {
    registrations.add(new Registration(this, module));
  }
}
