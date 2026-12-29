package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.EstadoAgenda;

public record EstadoAgendaDto(
        @JsonProperty("id_estado_agenda") Long idEstadoAgenda,
        @JsonProperty("cve_estado_agenda") String cveEstadoAgenda,
        @JsonProperty("des_estado_agenda") String desEstadoAgenda,
        @JsonProperty("ind_estado_final") Boolean indEstadoFinal,
        @JsonProperty("num_orden") Short numOrden,
        @JsonProperty("num_version_registro") Integer numVersionRegistro,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static EstadoAgendaDto de(EstadoAgenda e) {
        return new EstadoAgendaDto(e.getId(), e.getCveEstadoAgenda(), e.getDesEstadoAgenda(), e.getIndEstadoFinal(), e.getNumOrden(), e.getNumVersionRegistro(), e.getIndActivo());
    }
}
