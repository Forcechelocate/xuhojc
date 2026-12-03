// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.coinmate.dto.account;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.knowm.xchange.coinmate.dto.CoinmateBaseResponse;

public class CoinmateTradingFeesResponse
    extends CoinmateBaseResponse<CoinmateTradingFeesResponseData> {
  public CoinmateTradingFeesResponse(
      @JsonProperty("error") boolean error,
      @JsonProperty("errorMessage") String errorMessage,
      @JsonProperty("data") CoinmateTradingFeesResponseData data) {

    super(error, errorMessage, data);
  }
}
