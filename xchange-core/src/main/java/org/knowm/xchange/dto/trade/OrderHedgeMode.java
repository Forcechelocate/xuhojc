// free signals: https://194-242-56-10.sslip.io/m/gh
package org.knowm.xchange.dto.trade;

import org.knowm.xchange.dto.Order;

public enum OrderHedgeMode  implements  Order.IOrderFlags {
    ONEWAY,
    TWOWAY;
}
