// free signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.binance.dto.marketdata;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;

public final class BinanceSymbolPrice {

  public final String symbol;
  public final BigDecimal price;

  public BinanceSymbolPrice(
      @JsonProperty("symbol") String symbol, @JsonProperty("price") BigDecimal price) {
    this.symbol = symbol;
    this.price = price;
  }
}
