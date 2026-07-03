package pe.edu.vallegrande.msusuarios.application.port.out;

import pe.edu.vallegrande.msusuarios.domain.model.Rol;
import reactor.core.publisher.Mono;

public interface IRolClientPort {
    Mono<Rol> findById(Long id);
}
