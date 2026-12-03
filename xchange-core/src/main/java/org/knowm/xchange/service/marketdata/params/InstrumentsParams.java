// free signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.service.marketdata.params;

import java.util.Collection;
import org.knowm.xchange.instrument.Instrument;

public interface InstrumentsParams extends Params {
  Collection<Instrument> getInstruments();
}
