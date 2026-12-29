package mx.gob.imss.edj.catalogos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

public record RolPermisoRequest(
        @JsonProperty("id_rol") @NotNull Long idRol,
        @JsonProperty("id_permiso") @NotNull Long idPermiso) {
}
