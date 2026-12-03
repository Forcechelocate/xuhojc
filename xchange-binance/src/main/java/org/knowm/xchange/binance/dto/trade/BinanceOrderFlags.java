// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.binance.dto.trade;

import org.knowm.xchange.dto.Order.IOrderFlags;

public enum BinanceOrderFlags implements IOrderFlags {
  LIMIT_MAKER,
  REDUCE_ONLY
}
