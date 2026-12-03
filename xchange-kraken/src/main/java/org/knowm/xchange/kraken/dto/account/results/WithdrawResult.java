// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.kraken.dto.account.results;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.knowm.xchange.kraken.dto.KrakenResult;
import org.knowm.xchange.kraken.dto.account.Withdraw;

public class WithdrawResult extends KrakenResult<Withdraw> {

  public WithdrawResult(
      @JsonProperty("result") Withdraw result, @JsonProperty("error") String[] error) {
    super(result, error);
  }
}
