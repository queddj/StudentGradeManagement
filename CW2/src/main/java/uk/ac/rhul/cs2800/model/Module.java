package uk.ac.rhul.cs2800.model;

/**
 * Module class which stores the code and name of a module and whether it is mandatory
 * non-condonable.
 */
public class Module {

  private String code;
  private String name;
  private boolean mnc;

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
}
