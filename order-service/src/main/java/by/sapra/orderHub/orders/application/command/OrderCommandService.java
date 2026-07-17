package by.sapra.orderHub.orders.application.command;

import by.sapra.orderHub.orders.domain.aggregate.Order;
import by.sapra.orderHub.orders.domain.command.CreateOrderCommand;
import by.sapra.orderHub.orders.infrastructure.data.jpa.OrderRepository;
import by.sapra.orderHub.orders.infrastructure.data.metrics.annotation.BusinessMetrics;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderCommandService {
    private final OrderRepository repository;

    @BusinessMetrics(
            name = "orders.created",
            tags = {"operation=post", "type=write"}
    )
    public Order createOrder(CreateOrderCommand command) {
        log.info("Создание заказа на товары {}.", command);
        Order save = repository.save(new Order(command));
        log.info("Заказ {} сохранён.", save.getOrderNumber());
        return save;
    }
}
