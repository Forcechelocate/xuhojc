// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package info.bitrich.xchangestream.coinmate.v2.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CoinmatePingMessage {
  @JsonProperty("event")
  final String event = "ping";

  public CoinmatePingMessage() {}
}
