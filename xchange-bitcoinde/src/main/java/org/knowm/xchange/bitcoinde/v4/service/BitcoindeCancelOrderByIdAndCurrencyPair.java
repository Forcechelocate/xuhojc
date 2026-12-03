// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.bitcoinde.v4.service;

import org.knowm.xchange.currency.CurrencyPair;
import org.knowm.xchange.service.trade.params.CancelOrderParams;

public interface BitcoindeCancelOrderByIdAndCurrencyPair extends CancelOrderParams {

  CurrencyPair getCurrencyPair();

  String getId();
}
