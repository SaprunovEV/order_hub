package by.sapra.orderHub.orders.infrastructure.clients;

import by.sapra.orderHub.orders.domain.events.data.CreateOrderData;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationClient {
    private final WebClient notificationWebClient;


    public void notifyOrderCreated(CreateOrderData data) {
        log.info("Отправка из своей транзакции для создания заказа с id {}", data.getOrderId());

        notificationWebClient.post()
                .uri("/api/v1/notifications")
                .bodyValue(data)
                .retrieve()
                .toBodilessEntity()
                .block();
    }
}
