// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.simulated;

import java.math.BigDecimal;
import java.util.LinkedList;
import java.util.List;
import lombok.Data;

@Data
final class BookLevel {
  private final BigDecimal price;
  private final List<BookOrder> orders = new LinkedList<>();
}
