package mx.gob.imss.edj.catalogos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ServicioInstitucionalRequest(
        @JsonProperty("cve_servicio") @NotBlank @Size(max = 30) String cveServicio,
        @JsonProperty("des_servicio") @NotBlank @Size(max = 200) String desServicio,
        @JsonProperty("num_orden") Short numOrden,
        @JsonProperty("num_version_registro") Integer numVersionRegistro) {
}
