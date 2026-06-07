package com.example.delivery;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/deliveries")
public class DeliveryController {

    private final Map<String, Delivery> deliveries = new HashMap<>();

    @PostMapping
    public Delivery createDelivery(@RequestBody Delivery delivery) {
        String id = "D" + (deliveries.size() + 1);
        delivery.setDeliveryId(id);
        delivery.setStatus("ASSIGNED");
        deliveries.put(id, delivery);

        System.out.println("Delivery created for order: " + delivery.getOrderId());

        return delivery;
    }

    @GetMapping("/{id}")
    public Delivery getDelivery(@PathVariable String id) {
        return deliveries.getOrDefault(
                id,
                new Delivery(id, "ORD-100", "Gaza", "ASSIGNED")
        );
    }

    @PutMapping("/{id}/complete")
    public Delivery completeDelivery(@PathVariable String id) {
        Delivery delivery = deliveries.get(id);

        if (delivery == null) {
            delivery = new Delivery(id, "ORD-100", "Gaza", "DELIVERED");
            deliveries.put(id, delivery);
        } else {
            delivery.setStatus("DELIVERED");
        }

        System.out.println("Order delivered successfully: " + delivery.getOrderId());

        return delivery;
    }
}