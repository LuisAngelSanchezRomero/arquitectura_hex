package pe.edu.vallegrande.msroles.application.port.out;

import pe.edu.vallegrande.msroles.domain.model.Rol;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IRolRepositoryPort {
    Flux<Rol> findAllActive();
    Mono<Rol> findById(Long id);
    Mono<Rol> save(Rol rol);
}
