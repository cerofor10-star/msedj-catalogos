package mx.gob.imss.edj.catalogos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ParticipacionImssRequest(
        @JsonProperty("cve_participacion") @NotBlank @Size(max = 30) String cveParticipacion,
        @JsonProperty("des_participacion") @NotBlank @Size(max = 200) String desParticipacion,
        @JsonProperty("num_orden") Short numOrden,
        @JsonProperty("num_version_registro") Integer numVersionRegistro) {
}
