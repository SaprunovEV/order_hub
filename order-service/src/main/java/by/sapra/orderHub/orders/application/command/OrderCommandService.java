package by.sapra.orderHub.orders.application.command;

import by.sapra.orderHub.orders.domain.aggregate.Order;
import by.sapra.orderHub.orders.domain.command.CreateOrderCommand;
import by.sapra.orderHub.orders.infrastructure.data.jpa.OrderRepository;
import by.sapra.orderHub.orders.infrastructure.data.metrics.annotation.BusinessMetrics;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderCommandService {
    private final OrderRepository repository;

    @SneakyThrows
    @BusinessMetrics(
            name = "orders.created",
            tags = {"operation=post", "type=write"}
    )
    public Order createOrder(CreateOrderCommand command) {
        log.info("Создание заказа на товары {}.", command);

        int random = new Random().nextInt(100);

        log.info("Выпало число {}", random);

        if (random < 30) {
            log.warn("Чёт долго стали пахать в oeder'ах наших");
            Thread.sleep(300);
        } else if (random > 70) {
            log.error("Случилось нечто страшное в службе order-service");
            throw new RuntimeException("Вот это нечто страшное и случилось");
        }

        Order save = repository.save(new Order(command));
        log.info("Заказ {} сохранён.", save.getOrderNumber());
        return save;
    }
}
