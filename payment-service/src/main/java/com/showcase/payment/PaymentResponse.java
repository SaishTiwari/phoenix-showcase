
package com.showcase.payment;

import java.math.BigDecimal;

public record PaymentResponse(
        String transactionId,
        String orderId,
        BigDecimal amount,
        String status,
        String processedBy,
        long processId
) {
}
