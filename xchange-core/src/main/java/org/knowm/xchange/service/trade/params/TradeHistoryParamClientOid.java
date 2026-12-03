// free signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.service.trade.params;

/** {@link TradeHistoryParams} with client order id as param */
public interface TradeHistoryParamClientOid extends TradeHistoryParams {

  String getClientOid();

  void setClientOid(String clientOid);
}
