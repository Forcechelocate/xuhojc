// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.service.trade.params;

import org.knowm.xchange.currency.CurrencyPair;

public interface TradeHistoryParamCurrencyPair extends TradeHistoryParams, CurrencyPairParam {

  CurrencyPair getCurrencyPair();

  void setCurrencyPair(CurrencyPair pair);
}
