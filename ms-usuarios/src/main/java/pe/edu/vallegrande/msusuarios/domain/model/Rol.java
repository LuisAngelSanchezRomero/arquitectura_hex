package pe.edu.vallegrande.msusuarios.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Rol {
    private Long id;
    private String name;
    private String description;
    private Boolean active;
}
