// free signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.btcmarkets.dto.v3.account;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BTCMarketsAddressesResponse {
  public final String address;

  public BTCMarketsAddressesResponse(@JsonProperty("address") String address) {
    this.address = address;
  }
}
