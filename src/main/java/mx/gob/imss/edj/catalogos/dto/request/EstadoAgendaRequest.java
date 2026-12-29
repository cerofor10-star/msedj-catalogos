package mx.gob.imss.edj.catalogos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EstadoAgendaRequest(
        @JsonProperty("cve_estado_agenda") @NotBlank @Size(max = 30) String cveEstadoAgenda,
        @JsonProperty("des_estado_agenda") @NotBlank @Size(max = 200) String desEstadoAgenda,
        @JsonProperty("ind_estado_final") Boolean indEstadoFinal,
        @JsonProperty("num_orden") Short numOrden,
        @JsonProperty("num_version_registro") Integer numVersionRegistro) {
}
