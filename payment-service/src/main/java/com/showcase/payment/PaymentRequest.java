
package com.showcase.payment;

import java.math.BigDecimal;

public record PaymentRequest(
        String orderId,
        BigDecimal amount
) {
}
