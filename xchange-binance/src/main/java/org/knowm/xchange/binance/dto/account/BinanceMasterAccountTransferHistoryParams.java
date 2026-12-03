// free signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.binance.dto.account;

import org.knowm.xchange.service.trade.params.DefaultTradeHistoryParamsTimeSpan;

public class BinanceMasterAccountTransferHistoryParams extends DefaultTradeHistoryParamsTimeSpan {

  private String email;

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }
}
