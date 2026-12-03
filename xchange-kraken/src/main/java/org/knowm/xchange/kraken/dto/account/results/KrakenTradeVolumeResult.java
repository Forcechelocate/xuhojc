// free signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.kraken.dto.account.results;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.knowm.xchange.kraken.dto.KrakenResult;
import org.knowm.xchange.kraken.dto.account.KrakenTradeVolume;

public class KrakenTradeVolumeResult extends KrakenResult<KrakenTradeVolume> {

  /**
   * Constructor
   *
   * @param result
   * @param error
   */
  public KrakenTradeVolumeResult(
      @JsonProperty("result") KrakenTradeVolume result, @JsonProperty("error") String[] error) {

    super(result, error);
  }
}
