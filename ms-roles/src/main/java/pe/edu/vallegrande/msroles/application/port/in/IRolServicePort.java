package pe.edu.vallegrande.msroles.application.port.in;

import pe.edu.vallegrande.msroles.domain.model.Rol;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IRolServicePort {
    Flux<Rol> findAll();
    Mono<Rol> findById(Long id);
    Mono<Rol> create(Rol rol);
    Mono<Rol> update(Long id, Rol rol);
    Mono<Void> delete(Long id);
}
