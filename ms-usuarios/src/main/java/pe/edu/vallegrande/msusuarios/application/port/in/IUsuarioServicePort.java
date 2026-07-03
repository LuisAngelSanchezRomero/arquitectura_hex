package pe.edu.vallegrande.msusuarios.application.port.in;

import pe.edu.vallegrande.msusuarios.domain.model.Usuario;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IUsuarioServicePort {
    Flux<Usuario> findAll();
    Mono<Usuario> findById(Long id);
    Mono<Usuario> create(Usuario usuario);
    Mono<Usuario> update(Long id, Usuario usuario);
    Mono<Void> delete(Long id);
}
