package pe.edu.vallegrande.msroles.infrastructure.adapter.in.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pe.edu.vallegrande.msroles.application.port.in.IRolServicePort;
import pe.edu.vallegrande.msroles.domain.model.Rol;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class RolRest {

    private final IRolServicePort servicePort;

    @GetMapping
    public Flux<Rol> findAll() {
        return servicePort.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Rol> findById(@PathVariable Long id) {
        return servicePort.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Rol> create(@RequestBody Rol rol) {
        return servicePort.create(rol);
    }

    @PutMapping("/{id}")
    public Mono<Rol> update(@PathVariable Long id, @RequestBody Rol rol) {
        return servicePort.update(id, rol);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable Long id) {
        return servicePort.delete(id);
    }
}
