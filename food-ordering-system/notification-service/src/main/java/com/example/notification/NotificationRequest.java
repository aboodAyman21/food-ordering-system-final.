package com.example.notification;

public class NotificationRequest {
    private String userId;
    private String orderId;
    private String message;

    public NotificationRequest() {
    }

    public NotificationRequest(String userId, String orderId, String message) {
        this.userId = userId;
        this.orderId = orderId;
        this.message = message;
    }

    public String getUserId() {
        return userId;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getMessage() {
        return message;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}