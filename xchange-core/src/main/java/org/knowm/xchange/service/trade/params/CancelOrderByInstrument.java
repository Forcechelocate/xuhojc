// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.service.trade.params;

import org.knowm.xchange.instrument.Instrument;

public interface CancelOrderByInstrument extends CancelOrderParams {

  public Instrument getInstrument();
}
