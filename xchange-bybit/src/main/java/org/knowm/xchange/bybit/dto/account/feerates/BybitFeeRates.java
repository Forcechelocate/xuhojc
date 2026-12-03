// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.bybit.dto.account.feerates;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

@Builder
@Jacksonized
@Value
public class BybitFeeRates {

  @JsonProperty("list")
  List<BybitFeeRate> list;
}
