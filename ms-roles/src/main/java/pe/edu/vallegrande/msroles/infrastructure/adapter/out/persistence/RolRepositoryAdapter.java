package pe.edu.vallegrande.msroles.infrastructure.adapter.out.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pe.edu.vallegrande.msroles.application.port.out.IRolRepositoryPort;
import pe.edu.vallegrande.msroles.domain.model.Rol;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class RolRepositoryAdapter implements IRolRepositoryPort {

    private final RolRepository repository;

    @Override
    public Flux<Rol> findAllActive() {
        return repository.findByActiveTrue();
    }

    @Override
    public Mono<Rol> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Mono<Rol> save(Rol rol) {
        return repository.save(rol);
    }
}
