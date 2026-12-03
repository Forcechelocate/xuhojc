// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.utils;

/** A mutable Ticker class used for HttpTemplate testing. */
public class DummyTicker {

  long last;
  long volume;

  public long getLast() {

    return last;
  }

  public void setLast(long last) {

    this.last = last;
  }

  public long getVolume() {

    return volume;
  }

  public void setVolume(long volume) {

    this.volume = volume;
  }
}
