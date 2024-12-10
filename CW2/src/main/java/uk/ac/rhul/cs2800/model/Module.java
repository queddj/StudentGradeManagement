package uk.ac.rhul.cs2800.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
// import jakarta.persistence.JoinColumn;
// import jakarta.persistence.OneToOne;

/**
 * Module class which stores the code and name of a module and whether it is mandatory
 * non-condonable.
 */
@Entity
public class Module {
  @Id
  private String code;
  private String name;
  private boolean mnc;

  // @OneToMany(mappedBy = "module")
  // @JoinColumn(name = "module")
  // private Grade grade;

  /**
   * Default constructor for springboot.
   * 
   */
  public Module() {}

  /**
   * Constructor for the Module Class.
   *
   * @param code The unique code for the module.
   * @param name The name of the module.
   * @param mnc Checks if the module is mandatory non-condonable.
   */

  public Module(String code, String name, boolean mnc) {
    this.code = code;
    this.name = name;
    this.mnc = mnc;
  }

  /**
   * Getter for code.
   *
   * @return the code of the module
   */
  public String getCode() {
    return code;
  }

  /**
   * Getter for name.
   *
   * @return the name of the module.
   */
  public String getName() {
    return name;
  }

  /**
   * Getter for Mnc.
   *
   * @return whether mnc is true or false.
   */
  public boolean getMnc() {
    return mnc;
  }

  /**
   * Setter for code.
   *
   * @param code the code to be set
   */
  public void setCode(String code) {
    this.code = code;
  }

  /**
   * Setter for name.
   *
   * @param name the name to be set
   */
  public void setName(String name) {
    this.name = name;
  }

  /**
   * Setter for mnc.
   *
   * @param mnc sets whether or not the module is mandatory
   */
  public void setMnc(boolean mnc) {
    this.mnc = mnc;
  }
}
