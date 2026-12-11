
package com.showcase.payment;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

@Service
public class PaymentService {

    private final String instanceId;

    private final AtomicReference<FailureMode> failureMode =
            new AtomicReference<>(FailureMode.NORMAL);

    public PaymentService(
            @Value("${showcase.instance-id}") String instanceId
    ) {
        this.instanceId = instanceId;
    }

    public PaymentResponse processPayment(PaymentRequest request) {

        return new PaymentResponse(
                UUID.randomUUID().toString(),
                request.orderId(),
                request.amount(),
                "SUCCESS",
                instanceId,
                ProcessHandle.current().pid()
        );
    }

    public String getInstanceId() {
        return instanceId;
    }

    public FailureMode getFailureMode() {
        return failureMode.get();
    }

    public void setFailureMode(FailureMode mode) {
        failureMode.set(Objects.requireNonNull(mode));
    }

    public void simulateLatency() throws InterruptedException {
        Thread.sleep(3000);
    }
}
