package mx.gob.imss.edj.catalogos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PrioridadAgendaRequest(
        @JsonProperty("cve_prioridad") @NotBlank @Size(max = 30) String cvePrioridad,
        @JsonProperty("des_prioridad") @NotBlank @Size(max = 200) String desPrioridad,
        @JsonProperty("num_orden") Short numOrden,
        @JsonProperty("num_version_registro") Integer numVersionRegistro) {
}
