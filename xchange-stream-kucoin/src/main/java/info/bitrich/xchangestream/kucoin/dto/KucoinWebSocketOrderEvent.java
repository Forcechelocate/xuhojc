// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package info.bitrich.xchangestream.kucoin.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.ToString;

@ToString
public class KucoinWebSocketOrderEvent extends KucoinWebSocketEvent {
  @JsonProperty("data")
  public KucoinOrderEventData data;
}
