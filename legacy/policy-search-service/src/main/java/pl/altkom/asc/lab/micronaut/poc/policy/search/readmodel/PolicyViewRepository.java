package pl.altkom.asc.lab.micronaut.poc.policy.search.readmodel;

import reactor.core.publisher.Mono;
import java.util.List;
import pl.altkom.asc.lab.micronaut.poc.policy.search.service.api.v1.queries.findpolicy.FindPolicyQuery;

public interface PolicyViewRepository {

    Mono<List<PolicyView>> findAll(FindPolicyQuery query);

    void save(PolicyView view);
}
