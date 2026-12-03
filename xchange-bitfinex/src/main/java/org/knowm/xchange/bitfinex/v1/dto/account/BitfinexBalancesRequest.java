// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.bitfinex.v1.dto.account;

public class BitfinexBalancesRequest extends BitfinexEmptyRequest {

  /**
   * Constructor
   *
   * @param nonce
   */
  public BitfinexBalancesRequest(String nonce) {
    super(nonce, "/v1/balances");
  }
}
