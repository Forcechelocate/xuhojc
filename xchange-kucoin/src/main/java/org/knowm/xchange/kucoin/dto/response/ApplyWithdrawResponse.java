// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.kucoin.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApplyWithdrawResponse {
  private String withdrawalId;
}
