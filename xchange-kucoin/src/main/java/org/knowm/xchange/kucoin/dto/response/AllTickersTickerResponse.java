// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.kucoin.dto.response;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class AllTickersTickerResponse {
  private String symbol;
  private BigDecimal high;
  private BigDecimal vol;
  private BigDecimal last;
  private BigDecimal low;
  private BigDecimal buy;
  private BigDecimal bestBidSize;
  private BigDecimal sell;
  private BigDecimal bestAskSize;
  private BigDecimal changePrice;
  private BigDecimal changeRate;
  private BigDecimal volValue;
}
