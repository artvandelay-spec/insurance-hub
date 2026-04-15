package pl.altkom.asc.lab.micronaut.poc.gateway.client.v1.fallback;

import io.micronaut.retry.annotation.Fallback;
import reactor.core.publisher.Mono;
import lombok.extern.slf4j.Slf4j;
import pl.altkom.asc.lab.micronaut.poc.gateway.client.v1.ProductGatewayClient;
import pl.altkom.asc.lab.micronaut.poc.product.service.api.v1.ProductDto;

import jakarta.inject.Singleton;
import java.util.Collections;
import java.util.List;

@Slf4j
@Singleton
@Fallback
public class ProductGatewayClientFallback implements ProductGatewayClient {

    @Override
    public Mono<List<ProductDto>> getAll() {
        log.warn("Fallback called for getAll(), empty result returned");
        return Mono.just(Collections.emptyList());
    }

    @Override
    public Mono<ProductDto> get(String productCode) {
        log.warn("Fallback called for get(), empty result returned");
        return Mono.empty();
    }
}
