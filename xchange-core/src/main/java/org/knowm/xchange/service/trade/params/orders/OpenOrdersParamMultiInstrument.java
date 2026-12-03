// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.service.trade.params.orders;

import java.util.Collection;
import org.knowm.xchange.dto.trade.LimitOrder;
import org.knowm.xchange.instrument.Instrument;

public interface OpenOrdersParamMultiInstrument extends OpenOrdersParams {
  @Override
  default boolean accept(LimitOrder order) {
    return order != null
        && getInstruments() != null
        && getInstruments().contains(order.getCurrencyPair());
  }

  Collection<Instrument> getInstruments();

  void setInstruments(Collection<Instrument> instruments);
}
