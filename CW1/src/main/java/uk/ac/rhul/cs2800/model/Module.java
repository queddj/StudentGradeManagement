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
   * Module Constructor.
   */
  public Module(String code, String name, boolean mnc) {
    this.code = code;
    this.name = name;
    this.mnc = mnc;
  }

  public String getCode() {
    return code;
  }

  public String getName() {
    return name;
  }

  public boolean getMnc() {
    return mnc;
  }
}
