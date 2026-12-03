// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package info.bitrich.xchangestream.gateio.dto;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Event {
  SUBSCRIBE("subscribe"),
  UNSUBSCRIBE("unsubscribe"),
  API("api"),
  UPDATE("update");

  @JsonValue private final String value;
}
