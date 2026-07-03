package pe.edu.vallegrande.msroles.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.vallegrande.msroles.application.port.in.IRolServicePort;
import pe.edu.vallegrande.msroles.application.port.out.IRolRepositoryPort;
import pe.edu.vallegrande.msroles.domain.model.Rol;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class RolService implements IRolServicePort {

    private final IRolRepositoryPort repositoryPort;

    @Override
    public Flux<Rol> findAll() {
        return repositoryPort.findAllActive();
    }

    @Override
    public Mono<Rol> findById(Long id) {
        return repositoryPort.findById(id)
                .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND, "Rol no encontrado")));
    }

    @Override
    public Mono<Rol> create(Rol rol) {
        rol.setActive(true);
        return repositoryPort.save(rol);
    }

    @Override
    public Mono<Rol> update(Long id, Rol rol) {
        return findById(id)
                .flatMap(existing -> {
                    existing.setName(rol.getName());
                    existing.setDescription(rol.getDescription());
                    return repositoryPort.save(existing);
                });
    }

    @Override
    public Mono<Void> delete(Long id) {
        return findById(id)
                .flatMap(rol -> {
                    rol.setActive(false);
                    return repositoryPort.save(rol);
                })
                .then();
    }
}
