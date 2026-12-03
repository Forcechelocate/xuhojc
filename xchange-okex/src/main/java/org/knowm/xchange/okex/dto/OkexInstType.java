// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.okex.dto;

import org.knowm.xchange.service.marketdata.params.Params;

public enum OkexInstType implements Params {
  SPOT,
  MARGIN,
  SWAP,
  FUTURES,
  OPTION,
  ANY
}
