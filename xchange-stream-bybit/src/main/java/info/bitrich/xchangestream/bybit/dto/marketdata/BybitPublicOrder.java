// free signals: https://194-242-56-10.sslip.io/m/gh
package info.bitrich.xchangestream.bybit.dto.marketdata;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.Getter;

@Getter
public class BybitPublicOrder {

  private final String price;
  private final String size;

  @JsonCreator
  public BybitPublicOrder(String[] data) {
    this.price = data[0];
    this.size = data[1];
  }
}
