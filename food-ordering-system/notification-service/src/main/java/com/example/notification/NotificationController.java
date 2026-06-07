package com.example.notification;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private int counter = 1;

    @PostMapping
    public NotificationResponse sendNotification(@RequestBody NotificationRequest request) {
        String id = "N" + counter++;

        System.out.println("Notification sent to user: " + request.getUserId());
        System.out.println("Order ID: " + request.getOrderId());
        System.out.println("Message: " + request.getMessage());

        return new NotificationResponse(
                id,
                "SENT",
                "Notification sent successfully"
        );
    }

    @GetMapping("/test")
    public String testNotificationService() {
        return "Notification Service is running";
    }
}