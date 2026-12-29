package mx.gob.imss.edj.catalogos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ModalidadAgendaRequest(
        @JsonProperty("cve_modalidad") @NotBlank @Size(max = 30) String cveModalidad,
        @JsonProperty("des_modalidad") @NotBlank @Size(max = 200) String desModalidad,
        @JsonProperty("num_orden") Short numOrden,
        @JsonProperty("num_version_registro") Integer numVersionRegistro) {
}
