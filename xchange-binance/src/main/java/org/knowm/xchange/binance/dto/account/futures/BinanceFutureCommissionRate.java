// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.binance.dto.account.futures;

import lombok.Getter;

@Getter
public class BinanceFutureCommissionRate {

  private String symbol;
  private String makerCommissionRate;
  private String takerCommissionRate;
}
