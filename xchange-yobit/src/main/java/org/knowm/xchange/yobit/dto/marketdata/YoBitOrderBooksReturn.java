// free signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.yobit.dto.marketdata;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.Map;

@JsonDeserialize(using = YoBitOrderBooksDeserializer.class)
public class YoBitOrderBooksReturn {

  public final Map<String, YoBitOrderBook> orderBooks;

  public YoBitOrderBooksReturn(Map<String, YoBitOrderBook> tickers) {
    this.orderBooks = tickers;
  }
}
