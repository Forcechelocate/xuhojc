// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.coinbase.v2.dto.account;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.Getter;
import org.knowm.xchange.coinbase.v2.dto.account.transactions.CoinbaseTransactionV2;

@Getter
public class CoinbaseTransactionsResponse {
  private final List<CoinbaseTransactionV2> data;

  public CoinbaseTransactionsResponse(@JsonProperty("data") List<CoinbaseTransactionV2> data) {
    this.data = data;
  }
}
