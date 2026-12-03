// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.binance.dto;

import lombok.Getter;

@Getter
public enum ExchangeType {
  SPOT,
  FUTURES,
  INVERSE,
  PORTFOLIO_MARGIN;
}
