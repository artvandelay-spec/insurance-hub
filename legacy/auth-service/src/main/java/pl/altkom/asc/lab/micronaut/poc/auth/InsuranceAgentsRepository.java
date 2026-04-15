package pl.altkom.asc.lab.micronaut.poc.auth;

import java.util.Optional;
import java.util.UUID;

import io.micronaut.data.annotation.Query;
import io.micronaut.data.jdbc.annotation.JdbcRepository;
import io.micronaut.data.repository.GenericRepository;

@JdbcRepository(dialect = io.micronaut.data.model.query.builder.sql.Dialect.H2)
public interface InsuranceAgentsRepository extends GenericRepository<InsuranceAgent, UUID> {
    @Query("SELECT ia_.* FROM insurance_agent ia_ WHERE ia_.login = :login")
    Optional<InsuranceAgent> findByLogin(String login);

    InsuranceAgent save(InsuranceAgent agent);
}
