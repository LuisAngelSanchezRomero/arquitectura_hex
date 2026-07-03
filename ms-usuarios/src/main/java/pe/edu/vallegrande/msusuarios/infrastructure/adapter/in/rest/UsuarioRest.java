package pe.edu.vallegrande.msusuarios.infrastructure.adapter.in.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pe.edu.vallegrande.msusuarios.application.port.in.IUsuarioServicePort;
import pe.edu.vallegrande.msusuarios.domain.model.Usuario;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UsuarioRest {

    private final IUsuarioServicePort servicePort;

    @GetMapping
    public Flux<Usuario> findAll() {
        return servicePort.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Usuario> findById(@PathVariable Long id) {
        return servicePort.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Usuario> create(@RequestBody Usuario usuario) {
        return servicePort.create(usuario);
    }

    @PutMapping("/{id}")
    public Mono<Usuario> update(@PathVariable Long id, @RequestBody Usuario usuario) {
        return servicePort.update(id, usuario);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable Long id) {
        return servicePort.delete(id);
    }
}
