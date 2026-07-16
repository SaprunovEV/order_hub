package by.sapra.orderhub.notification.interfaces.web.v1.controllers;

import by.sapra.orderhub.notification.interfaces.web.v1.models.NotificationPayload;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/notifications")
@Slf4j
public class NotificationController {
    @SneakyThrows
    @PostMapping
    public ResponseEntity<Void> notify(@RequestBody NotificationPayload payload) {

        log.info("Пришел запрос на отправку с id {}, с типом {}", payload.orderId(), payload.eventType());

        Thread.sleep(200);

        log.info("Запрос с id {} был отправлен", payload.orderId());

        return ResponseEntity.noContent().build();
    }
}
