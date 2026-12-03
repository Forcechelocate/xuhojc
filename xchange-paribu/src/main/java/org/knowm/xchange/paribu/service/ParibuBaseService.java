// free signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.paribu.service;

import org.knowm.xchange.Exchange;
import org.knowm.xchange.service.BaseExchangeService;
import org.knowm.xchange.service.BaseService;

/**
 * @author semihunaldi
 */
public class ParibuBaseService extends BaseExchangeService implements BaseService {

  /**
   * Constructor
   *
   * @param exchange
   */
  public ParibuBaseService(Exchange exchange) {

    super(exchange);
  }
}
