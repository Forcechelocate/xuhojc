// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.hitbtc.v2;

import org.junit.jupiter.api.BeforeAll;
import org.knowm.xchange.Exchange;
import org.knowm.xchange.ExchangeFactory;
import org.knowm.xchange.ExchangeSpecification;

public class BaseServiceTest {

  protected static ExchangeSpecification exchangeSpecification;
  protected static Exchange exchange;

  @BeforeAll
  static void setUpBaseClass() {
    exchangeSpecification = new ExchangeSpecification(HitbtcExchange.class);
    exchange = ExchangeFactory.INSTANCE.createExchange(exchangeSpecification);
  }

  public static Exchange exchange() {
    return exchange;
  }
}
