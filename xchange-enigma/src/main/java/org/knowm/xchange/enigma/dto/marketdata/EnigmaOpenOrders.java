// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.enigma.dto.marketdata;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import org.knowm.xchange.enigma.dto.BaseResponse;

@Setter
@Getter
public class EnigmaOpenOrders extends BaseResponse {

  @JsonProperty("timestamp")
  private Date timestamp;

  @JsonProperty("bids")
  private List<List<BigDecimal>> bids;

  @JsonProperty("asks")
  private List<List<BigDecimal>> asks;
}
