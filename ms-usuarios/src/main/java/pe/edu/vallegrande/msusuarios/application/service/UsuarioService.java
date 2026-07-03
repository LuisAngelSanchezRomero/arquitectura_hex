package pe.edu.vallegrande.msusuarios.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.vallegrande.msusuarios.application.port.in.IUsuarioServicePort;
import pe.edu.vallegrande.msusuarios.application.port.out.IUsuarioRepositoryPort;
import pe.edu.vallegrande.msusuarios.application.port.out.IRolClientPort;
import pe.edu.vallegrande.msusuarios.domain.model.Usuario;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UsuarioService implements IUsuarioServicePort {

    private final IUsuarioRepositoryPort repositoryPort;
    private final IRolClientPort rolClientPort;

    @Override
    public Flux<Usuario> findAll() {
        return repositoryPort.findAllActive();
    }

    @Override
    public Mono<Usuario> findById(Long id) {
        return repositoryPort.findById(id)
                .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado")));
    }

    @Override
    public Mono<Usuario> create(Usuario usuario) {
        Long roleId = Long.parseLong(usuario.getRoleId());
        return rolClientPort.findById(roleId)
                .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND, "Rol no encontrado")))
                .flatMap(rol -> {
                    usuario.setActive(true);
                    return repositoryPort.save(usuario);
                });
    }

    @Override
    public Mono<Usuario> update(Long id, Usuario usuario) {
        return findById(id)
                .flatMap(existing -> {
                    existing.setUsername(usuario.getUsername());
                    existing.setEmail(usuario.getEmail());
                    existing.setRoleId(usuario.getRoleId());
                    return repositoryPort.save(existing);
                });
    }

    @Override
    public Mono<Void> delete(Long id) {
        return findById(id)
                .flatMap(usuario -> {
                    usuario.setActive(false);
                    return repositoryPort.save(usuario);
                })
                .then();
    }
}
