package pe.edu.vallegrande.msusuarios.infrastructure.adapter.out.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pe.edu.vallegrande.msusuarios.application.port.out.IUsuarioRepositoryPort;
import pe.edu.vallegrande.msusuarios.domain.model.Usuario;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class UsuarioRepositoryAdapter implements IUsuarioRepositoryPort {

    private final UsuarioRepository repository;

    @Override
    public Flux<Usuario> findAllActive() {
        return repository.findByActiveTrue();
    }

    @Override
    public Mono<Usuario> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Mono<Usuario> save(Usuario usuario) {
        return repository.save(usuario);
    }
}
