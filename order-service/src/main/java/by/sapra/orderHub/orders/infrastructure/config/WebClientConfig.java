package by.sapra.orderHub.orders.infrastructure.config;

import io.opentelemetry.api.OpenTelemetry;
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.context.Context;
import io.opentelemetry.context.propagation.TextMapPropagator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
@Slf4j
public class WebClientConfig {

    @Value("${url.notification}")
    private String notificationUrl;

    @Bean
    public WebClient notificationWebClient(OpenTelemetry openTelemetry) {
        TextMapPropagator propagator = openTelemetry.getPropagators().getTextMapPropagator();
        return WebClient.builder()
                .baseUrl(notificationUrl)
                .filter((request, next) -> {
                    // Извлекаем текущий SpanContext
                    Span currentSpan = Span.current();
                    log.info("currentSpan id {}", currentSpan.getSpanContext().getSpanId());
                    if (currentSpan != null && currentSpan.getSpanContext().isValid()) {
                        // Создаём мутабельный контекст для записи заголовков
                        Context context = Context.current().with(Span.wrap(currentSpan.getSpanContext()));
                        // Создаём заголовки
                        HttpHeaders headers = new HttpHeaders();
                        propagator.inject(
                                context,
                                headers,
                                (carrier, key, value) -> carrier.set(key, value)
                        );
                        // Добавляем заголовки к запросу
                        ClientRequest newRequest = ClientRequest.from(request)
                                .headers(httpHeaders -> httpHeaders.addAll(headers))
                                .build();
                        return next.exchange(newRequest);
                    }
                    return next.exchange(request);
                })
                .build();
    }
}
