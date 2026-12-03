// free signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.coinmate.dto.trade;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import org.knowm.xchange.coinmate.dto.CoinmateBaseResponse;

public class CoinmateTransferHistory
    extends CoinmateBaseResponse<ArrayList<CoinmateTransferHistoryEntry>> {

  public CoinmateTransferHistory(
      @JsonProperty("error") boolean error,
      @JsonProperty("errorMessage") String errorMessage,
      @JsonProperty("data") ArrayList<CoinmateTransferHistoryEntry> data) {

    super(error, errorMessage, data);
  }
}
