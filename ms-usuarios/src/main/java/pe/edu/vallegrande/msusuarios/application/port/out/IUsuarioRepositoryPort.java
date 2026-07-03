package pe.edu.vallegrande.msusuarios.application.port.out;

import pe.edu.vallegrande.msusuarios.domain.model.Usuario;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IUsuarioRepositoryPort {
    Flux<Usuario> findAllActive();
    Mono<Usuario> findById(Long id);
    Mono<Usuario> save(Usuario usuario);
}
