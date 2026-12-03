// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package info.bitrich.xchangestream.coincheck.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public enum CoincheckSubscriptionNames {
  ORDERBOOK("orderbook"),
  TRADES("trades");

  @Getter private final String name;

  public String toString() {
    return getName();
  }
}
