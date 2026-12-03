// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.service.trade.params;

/** {@link TradeHistoryParams} with id of single trade as param */
public interface TradeHistoryParamTransactionId extends TradeHistoryParams {
  String getTransactionId();

  void setTransactionId(String txId);
}
