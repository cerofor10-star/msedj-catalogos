package mx.gob.imss.edj.catalogos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RolRequest(
        @JsonProperty("cve_rol") @NotBlank @Size(max = 30) String cveRol,
        @JsonProperty("des_rol") @NotBlank @Size(max = 200) String desRol,
        @JsonProperty("ind_ambito_nacional") Boolean indAmbitoNacional,
        @JsonProperty("num_orden") Short numOrden) {
}
