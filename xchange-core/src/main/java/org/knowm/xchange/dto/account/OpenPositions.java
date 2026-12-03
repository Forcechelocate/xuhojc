// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.dto.account;

import java.io.Serializable;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OpenPositions implements Serializable {

  private List<OpenPosition> openPositions;
}
