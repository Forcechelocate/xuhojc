// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package info.bitrich.xchangestream.kraken.dto.common;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum ChannelMessageType {
  @JsonProperty("snapshot")
  SNAPSHOT,

  @JsonProperty("update")
  UPDATE,
}
