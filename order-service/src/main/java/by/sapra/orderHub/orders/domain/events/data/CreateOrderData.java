package by.sapra.orderHub.orders.domain.events.data;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class CreateOrderData {
    private String orderId;
    private String eventType;
}
