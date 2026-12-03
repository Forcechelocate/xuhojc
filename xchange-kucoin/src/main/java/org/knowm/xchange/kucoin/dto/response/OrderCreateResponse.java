// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
/** Copyright 2019 Mek Global Limited. */
package org.knowm.xchange.kucoin.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrderCreateResponse {

  @JsonProperty("orderId")
  private String orderId;

  @JsonProperty("clientOrderId")
  private String clientOrderId;
}
