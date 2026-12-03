// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package info.bitrich.xchangestream.service.exception;

/**
 * Exception indicating that call cannot be completed because not connected to the exchange's
 * streaming API.
 */
public class NotConnectedException extends RuntimeException {

  private static final long serialVersionUID = 486649649653058827L;
}
