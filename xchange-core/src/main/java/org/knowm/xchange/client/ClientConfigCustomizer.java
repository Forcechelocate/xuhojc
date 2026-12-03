// free signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.client;

import si.mazi.rescu.ClientConfig;

public interface ClientConfigCustomizer {

  void customize(ClientConfig clientConfig);
}
