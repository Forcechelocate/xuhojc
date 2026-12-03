// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.exceptions;

/** An exception indicating the request rate limit has been exceeded */
public class FrequencyLimitExceededException extends ExchangeException {

  public FrequencyLimitExceededException(String message) {
    super(message);
  }

  public FrequencyLimitExceededException() {
    super("Too many attempts made in a given time window.");
  }
}
