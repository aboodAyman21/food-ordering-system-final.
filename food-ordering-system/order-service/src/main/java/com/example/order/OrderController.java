package com.example.order;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.UUID;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final RestTemplate restTemplate;

    @Value("${payment.service.url:http://localhost:8081}")
    private String paymentServiceUrl;

    public OrderController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @PostMapping
    public OrderResponse createOrder(@RequestBody OrderRequest request) {
        String orderId = "ORD-" + UUID.randomUUID().toString().substring(0, 6);

        PaymentRequest paymentRequest = new PaymentRequest(orderId, request.getAmount());

        PaymentResponse paymentResponse = restTemplate.postForObject(
                paymentServiceUrl + "/payments",
                paymentRequest,
                PaymentResponse.class
        );

        return new OrderResponse(orderId, "CREATED", paymentResponse.getStatus(), paymentResponse.getPaymentId());
    }

    @GetMapping("/test")
    public String testOrderService() {
        return "Order Service is running";
    }
}
