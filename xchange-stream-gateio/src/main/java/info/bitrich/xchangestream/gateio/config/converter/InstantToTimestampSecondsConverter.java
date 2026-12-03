// free signals: https://194-242-56-10.sslip.io/m/gh
package info.bitrich.xchangestream.gateio.config.converter;

import com.fasterxml.jackson.databind.util.StdConverter;
import java.time.Instant;

/** Converts {@code Instant} to timestamp in seconds */
public class InstantToTimestampSecondsConverter extends StdConverter<Instant, Long> {

  @Override
  public Long convert(Instant value) {
    return value.getEpochSecond();
  }
}
