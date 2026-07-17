package by.sapra.orderhub.notification.interfaces.web.v1.controllers;

import by.sapra.orderhub.notification.interfaces.web.v1.models.NotificationPayload;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
@RequestMapping("/api/v1/notifications")
@Slf4j
public class NotificationController {
    @SneakyThrows
    @PostMapping
    public ResponseEntity<Void> notify(@RequestBody NotificationPayload payload) {

        log.info("Пришел запрос на отправку с id {}, с типом {}", payload.orderId(), payload.eventType());

        int random = new Random().nextInt(100);

        log.info("Выпало число {}", random);

        if (random < 15) {
            log.warn("Чёт долго стали пахать в notification'ах наших");
            Thread.sleep(150);
        } else if (random > 65) {
            log.error("Случилось нечто страшное в службе notification-service с заказом {}", payload.orderId());
            throw new RuntimeException("Вот это нечто страшное и случилось с заказом " + payload.orderId());
        }


        log.info("Запрос с id {} был отправлен", payload.orderId());

        return ResponseEntity.noContent().build();
    }
}
