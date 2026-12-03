// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.latoken.dto.trade;

import com.fasterxml.jackson.annotation.JsonCreator;
import org.knowm.xchange.exceptions.ExchangeException;

public enum LatokenOrderStatus {
  active,
  partiallyFilled,
  filled,
  canceling,
  cancelled;

  @JsonCreator
  public static LatokenOrderStatus parse(String s) {
    try {
      return LatokenOrderStatus.valueOf(s);
    } catch (Exception e) {
      throw new ExchangeException("Unknown LatokenOrderStatus " + s + ".");
    }
  }
}
