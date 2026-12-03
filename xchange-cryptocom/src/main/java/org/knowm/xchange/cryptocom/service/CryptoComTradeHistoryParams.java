// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.cryptocom.service;

import java.util.Date;
import lombok.Data;
import org.knowm.xchange.instrument.Instrument;
import org.knowm.xchange.service.trade.params.TradeHistoryParamInstrument;
import org.knowm.xchange.service.trade.params.TradeHistoryParamLimit;
import org.knowm.xchange.service.trade.params.TradeHistoryParamsTimeSpan;

@Data
public class CryptoComTradeHistoryParams
    implements TradeHistoryParamInstrument, TradeHistoryParamsTimeSpan, TradeHistoryParamLimit {

  private Instrument instrument;
  private Date startTime;
  private Date endTime;
  private Integer limit;
}
