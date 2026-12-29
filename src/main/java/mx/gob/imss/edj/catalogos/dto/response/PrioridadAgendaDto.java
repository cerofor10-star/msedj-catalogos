package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.PrioridadAgenda;

public record PrioridadAgendaDto(
        @JsonProperty("id_prioridad_agenda") Long idPrioridadAgenda,
        @JsonProperty("cve_prioridad") String cvePrioridad,
        @JsonProperty("des_prioridad") String desPrioridad,
        @JsonProperty("num_orden") Short numOrden,
        @JsonProperty("num_version_registro") Integer numVersionRegistro,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static PrioridadAgendaDto de(PrioridadAgenda e) {
        return new PrioridadAgendaDto(e.getId(), e.getCvePrioridad(), e.getDesPrioridad(), e.getNumOrden(), e.getNumVersionRegistro(), e.getIndActivo());
    }
}
