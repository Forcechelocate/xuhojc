// free signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.service.trade.params;

public interface CancelOrderByIdParams extends CancelOrderParams {
  String getOrderId();
}
