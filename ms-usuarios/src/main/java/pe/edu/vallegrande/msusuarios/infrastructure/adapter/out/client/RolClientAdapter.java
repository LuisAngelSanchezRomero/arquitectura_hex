package pe.edu.vallegrande.msusuarios.infrastructure.adapter.out.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import pe.edu.vallegrande.msusuarios.application.port.out.IRolClientPort;
import pe.edu.vallegrande.msusuarios.domain.model.Rol;
import reactor.core.publisher.Mono;

@Component
public class RolClientAdapter implements IRolClientPort {

    private final WebClient webClient;

    public RolClientAdapter(@Value("${ROLES_SERVICE_URL:http://localhost:8081}") String rolesUrl) {
        this.webClient = WebClient.builder()
                .baseUrl(rolesUrl)
                .build();
    }

    @Override
    public Mono<Rol> findById(Long id) {
        return webClient.get()
                .uri("/api/roles/{id}", id)
                .retrieve()
                .bodyToMono(Rol.class);
    }
}
