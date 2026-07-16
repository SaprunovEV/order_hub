package by.sapra.orderHub.orders.domain.events;

import by.sapra.orderHub.orders.domain.events.data.CreateOrderData;
import lombok.Getter;

@Getter
public class CreateOrderEvent {
    private CreateOrderData data;

    public CreateOrderEvent(CreateOrderData data) {
        this.data = data;
    }
}
