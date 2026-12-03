// free signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.kucoin.dto.response;

import java.util.List;
import lombok.Data;

@Data
public class WebsocketResponse {
  private String token;
  private List<InstanceServer> instanceServers;

  @Data
  public static class InstanceServer {
    private String endpoint;
    private boolean encrypt;
    private String protocol;
    private int pingInterval;
    private int pingTimeout;
  }
}
