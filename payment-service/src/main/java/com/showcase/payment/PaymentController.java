
package com.showcase.payment;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/health")
    public ResponseEntity<String> health()
            throws InterruptedException {

        FailureMode mode = paymentService.getFailureMode();

        if (mode == FailureMode.UNAVAILABLE) {
            return ResponseEntity.status(
                    HttpStatus.SERVICE_UNAVAILABLE
            ).body("DOWN");
        }

        if (mode == FailureMode.LATENCY) {
            paymentService.simulateLatency();
        }

        return ResponseEntity.ok("UP");
    }

    @GetMapping("/api/info")
    public Map<String, Object> information() {

        return Map.of(
                "instanceId", paymentService.getInstanceId(),
                "processId", ProcessHandle.current().pid(),
                "failureMode", paymentService.getFailureMode()
        );
    }

    @PostMapping("/api/failure")
    public Map<String, Object> changeFailureMode(
            @RequestParam FailureMode mode
    ) {

        paymentService.setFailureMode(mode);

        return Map.of(
                "instanceId", paymentService.getInstanceId(),
                "failureMode", paymentService.getFailureMode()
        );
    }

    @PostMapping("/api/payments")
    public ResponseEntity<?> processPayment(
            @RequestBody PaymentRequest request
    ) throws InterruptedException {

        if (request == null
                || request.orderId() == null
                || request.orderId().isBlank()
                || request.amount() == null
                || request.amount().compareTo(BigDecimal.ZERO) <= 0) {

            return ResponseEntity.badRequest().body(
                    Map.of("error", "Invalid payment request")
            );
        }

        FailureMode mode = paymentService.getFailureMode();

        switch (mode) {

            case UNAVAILABLE:
                return ResponseEntity.status(
                        HttpStatus.SERVICE_UNAVAILABLE
                ).body(Map.of(
                        "error", "Payment service unavailable"
                ));

            case APPLICATION_ERROR:
                return ResponseEntity.status(
                        HttpStatus.INTERNAL_SERVER_ERROR
                ).body(Map.of(
                        "error", "Simulated application error"
                ));

            case LATENCY:
                paymentService.simulateLatency();
                break;

            case NORMAL:
                break;
        }

        return ResponseEntity.ok(
                paymentService.processPayment(request)
        );
    }
}
