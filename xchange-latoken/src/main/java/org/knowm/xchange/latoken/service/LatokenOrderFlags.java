// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.latoken.service;

import org.knowm.xchange.dto.Order.IOrderFlags;

public interface LatokenOrderFlags extends IOrderFlags {

  /** Used in fields {@code clientOrderId} */
  String getClientId();
}
