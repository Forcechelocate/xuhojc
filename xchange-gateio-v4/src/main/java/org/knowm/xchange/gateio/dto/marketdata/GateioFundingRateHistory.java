// free signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.gateio.dto.marketdata;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.time.Instant;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class GateioFundingRateHistory {

  private final Instant timestamp;
  private final BigDecimal rate;

  public GateioFundingRateHistory(
      @JsonProperty("t") long timestamp, @JsonProperty("r") BigDecimal rate) {
    this.timestamp = Instant.ofEpochSecond(timestamp);
    this.rate = rate;
  }
}
