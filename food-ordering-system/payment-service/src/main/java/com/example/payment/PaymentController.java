package com.example.payment;

import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @PostMapping
    public PaymentResponse pay(@RequestBody PaymentRequest request) {
        return new PaymentResponse(
                "PAY-" + UUID.randomUUID().toString().substring(0, 6),
                request.getOrderId(),
                "SUCCESS"
        );
    }

    @GetMapping("/test")
    public String testPaymentService() {
        return "Payment Service is running";
    }
}
