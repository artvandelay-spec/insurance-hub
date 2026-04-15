package pl.altkom.asc.lab.micronaut.poc.pricing.domain;

import java.util.Optional;
import io.micronaut.data.repository.GenericRepository;
import io.micronaut.data.annotation.*;
import io.micronaut.data.model.*;

@Repository
public interface Tariffs extends GenericRepository<Tariff, Long>  {

    @Query("FROM Tariff t WHERE t.code = :code")
    Optional<Tariff> findByCode(String code);
    
    @Query("FROM Tariff t WHERE t.code = :code")
    Tariff getByCode(String code);

    Tariff save(Tariff tariff);
}
