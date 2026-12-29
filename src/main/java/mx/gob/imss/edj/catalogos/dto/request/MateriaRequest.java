package mx.gob.imss.edj.catalogos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MateriaRequest(
        @JsonProperty("cve_materia") @NotBlank @Size(max = 30) String cveMateria,
        @JsonProperty("des_materia") @NotBlank @Size(max = 200) String desMateria,
        @JsonProperty("num_orden") Short numOrden,
        @JsonProperty("num_version_registro") Integer numVersionRegistro) {
}
