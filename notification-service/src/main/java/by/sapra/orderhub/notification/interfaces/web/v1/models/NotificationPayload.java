package by.sapra.orderhub.notification.interfaces.web.v1.models;

public record NotificationPayload(
        Long orderId,
        String eventType
) {}
