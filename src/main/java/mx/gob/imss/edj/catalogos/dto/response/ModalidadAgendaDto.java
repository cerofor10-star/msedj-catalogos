package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.ModalidadAgenda;

public record ModalidadAgendaDto(
        @JsonProperty("id_modalidad_agenda") Long idModalidadAgenda,
        @JsonProperty("cve_modalidad") String cveModalidad,
        @JsonProperty("des_modalidad") String desModalidad,
        @JsonProperty("num_orden") Short numOrden,
        @JsonProperty("num_version_registro") Integer numVersionRegistro,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static ModalidadAgendaDto de(ModalidadAgenda e) {
        return new ModalidadAgendaDto(e.getId(), e.getCveModalidad(), e.getDesModalidad(), e.getNumOrden(), e.getNumVersionRegistro(), e.getIndActivo());
    }
}
