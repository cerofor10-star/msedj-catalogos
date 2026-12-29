package mx.gob.imss.edj.catalogos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PermisoRequest(
        @JsonProperty("cve_permiso") @NotBlank @Size(max = 30) String cvePermiso,
        @JsonProperty("des_permiso") @NotBlank @Size(max = 200) String desPermiso,
        @JsonProperty("num_orden") Short numOrden) {
}
