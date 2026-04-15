package pl.altkom.asc.lab.micronaut.poc.gateway.client.v1.fallback;

import io.micronaut.retry.annotation.Fallback;
import reactor.core.publisher.Mono;
import lombok.extern.slf4j.Slf4j;
import pl.altkom.asc.lab.micronaut.poc.policy.search.service.api.v1.PolicySearchOperations;
import pl.altkom.asc.lab.micronaut.poc.policy.search.service.api.v1.queries.findpolicy.FindPolicyQueryResult;

import jakarta.inject.Singleton;

@Slf4j
@Singleton
@Fallback
public class PolicySearchGatewayClientFallback implements PolicySearchOperations {
    @Override
    public Mono<FindPolicyQueryResult> policies(String queryText) {
        log.warn("Fallback called for policies() with queryText: {}, empty result returned",
                queryText);
        return Mono.just(FindPolicyQueryResult.empty());
    }
}
