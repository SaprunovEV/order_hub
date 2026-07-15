package by.sapra.orderHub.orders.application.listeners;

import by.sapra.orderHub.orders.domain.events.CreateOrderEvent;
import by.sapra.orderHub.orders.infrastructure.clients.NotificationClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderListener {
    private final NotificationClient client;


    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void createOrderListener(CreateOrderEvent event) {
        log.info("Подготовка к отправке события создания заказа с id: {}", event.getData().getOrderId());

        client.notifyOrderCreated(event.getData());

        log.info("Заказ с id {}, был отправлен", event.getData().getOrderId());
    }
}
