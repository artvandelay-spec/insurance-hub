package pl.altkom.asc.lab.micronaut.poc.policy.search.queries.findpolicy;

import reactor.core.publisher.Mono;
import lombok.RequiredArgsConstructor;
import pl.altkom.asc.lab.micronaut.poc.command.bus.QueryHandler;
import pl.altkom.asc.lab.micronaut.poc.policy.search.service.api.v1.queries.findpolicy.FindPolicyQuery;
import pl.altkom.asc.lab.micronaut.poc.policy.search.service.api.v1.queries.findpolicy.FindPolicyQueryResult;
import pl.altkom.asc.lab.micronaut.poc.policy.search.readmodel.PolicyViewRepository;

import jakarta.inject.Singleton;

@Singleton
@RequiredArgsConstructor
public class FindPolicyQueryHandler implements QueryHandler<Mono<FindPolicyQueryResult>, FindPolicyQuery> {

    private final PolicyViewRepository policyViewRepository;

    @Override
    public Mono<FindPolicyQueryResult> handle(FindPolicyQuery query) {
        return policyViewRepository
                .findAll(query)
                .map(PolicyQueryResultAssembler::constructResult);
    }

}
