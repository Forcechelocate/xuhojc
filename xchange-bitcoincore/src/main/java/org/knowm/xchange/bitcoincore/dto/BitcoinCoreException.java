// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.bitcoincore.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BitcoinCoreException extends RuntimeException {

  private final String error;

  public BitcoinCoreException(@JsonProperty("error") String error) {
    this.error = error;
  }

  @Override
  public String getMessage() {
    return error;
  }
}
