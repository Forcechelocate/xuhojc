// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.utils.timestamp;

public final class UnixTimestampFactory implements TimestampFactory {

  public static final UnixTimestampFactory INSTANCE = new UnixTimestampFactory();

  private UnixTimestampFactory() {}

  @Override
  public Long createValue() {
    return System.currentTimeMillis() / 1000L;
  }
}
