package pe.edu.vallegrande.msroles.infrastructure.adapter.out.persistence;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import pe.edu.vallegrande.msroles.domain.model.Rol;
import reactor.core.publisher.Flux;

public interface RolRepository extends ReactiveCrudRepository<Rol, Long> {
    Flux<Rol> findByActiveTrue();
}
