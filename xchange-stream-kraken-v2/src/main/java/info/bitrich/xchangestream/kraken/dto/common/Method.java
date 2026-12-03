// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package info.bitrich.xchangestream.kraken.dto.common;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum Method {
  @JsonProperty("subscribe")
  SUBSCRIBE,

  @JsonProperty("unsubscribe")
  UNSUBSCRIBE
}
