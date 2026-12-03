// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.gateio.dto.trade;

import lombok.AllArgsConstructor;
import org.knowm.xchange.dto.Order;

@AllArgsConstructor
public class GateioOrderFlags implements Order.IOrderFlags {
  public GateioTimeInForce timeInForce;
}
