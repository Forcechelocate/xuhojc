// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.gemini.v1.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class GeminiException extends RuntimeException {

  @JsonProperty("message")
  private String message;

  public GeminiException(@JsonProperty("message") String message) {

    super();
    this.message = message;
  }

  public String getMessage() {

    return message;
  }
}
