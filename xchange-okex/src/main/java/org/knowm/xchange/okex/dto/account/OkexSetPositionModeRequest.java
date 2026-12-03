// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.okex.dto.account;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

/** https://www.okx.com/docs-v5/en/#rest-api-account-set-position-mode */
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class OkexSetPositionModeRequest {

  @JsonProperty("posMode")
  private String posMode;
}
