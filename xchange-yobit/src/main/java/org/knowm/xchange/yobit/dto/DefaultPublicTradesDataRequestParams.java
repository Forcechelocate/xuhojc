// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.yobit.dto;

import org.knowm.xchange.currency.CurrencyPair;

public class DefaultPublicTradesDataRequestParams
    extends MultiCurrencyPublicTradesDataRequestParams {

  public DefaultPublicTradesDataRequestParams(CurrencyPair currencyPair) {
    super(currencyPair);
  }

  public CurrencyPair getCurrencyPair() {
    return currencyPairs.iterator().next();
  }
}
