// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.service.trade.params;

/** {@link TradeHistoryParams} with order id as param */
public interface TradeHistoryParamOrderId extends TradeHistoryParams {

  String getOrderId();

  void setOrderId(String orderId);
}
