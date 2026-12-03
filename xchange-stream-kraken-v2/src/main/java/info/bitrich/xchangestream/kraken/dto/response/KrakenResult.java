// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package info.bitrich.xchangestream.kraken.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;
import lombok.extern.jackson.Jacksonized;

@Data
@Builder
@Jacksonized
public class KrakenResult<V> {

  @JsonProperty("result")
  private final V result;

  @JsonProperty("error")
  private final String[] error;
}
