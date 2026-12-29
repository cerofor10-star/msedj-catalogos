package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.ParticipacionImss;

public record ParticipacionImssDto(
        @JsonProperty("id_participacion_imss") Long idParticipacionImss,
        @JsonProperty("cve_participacion") String cveParticipacion,
        @JsonProperty("des_participacion") String desParticipacion,
        @JsonProperty("num_orden") Short numOrden,
        @JsonProperty("num_version_registro") Integer numVersionRegistro,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static ParticipacionImssDto de(ParticipacionImss e) {
        return new ParticipacionImssDto(e.getId(), e.getCveParticipacion(), e.getDesParticipacion(), e.getNumOrden(), e.getNumVersionRegistro(), e.getIndActivo());
    }
}
