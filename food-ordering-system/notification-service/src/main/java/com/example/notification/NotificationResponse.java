package com.example.notification;

public class NotificationResponse {
    private String notificationId;
    private String status;
    private String message;

    public NotificationResponse() {
    }

    public NotificationResponse(String notificationId, String status, String message) {
        this.notificationId = notificationId;
        this.status = status;
        this.message = message;
    }

    public String getNotificationId() {
        return notificationId;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public void setNotificationId(String notificationId) {
        this.notificationId = notificationId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}