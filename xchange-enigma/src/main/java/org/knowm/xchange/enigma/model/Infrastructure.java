// free signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.enigma.model;

public enum Infrastructure {
  DEVELOPMENT("dev"),
  PRODUCTION("prod");

  private String value;

  private Infrastructure(String value) {
    this.value = value;
  }

  public String getValue() {
    return this.value;
  }
}
