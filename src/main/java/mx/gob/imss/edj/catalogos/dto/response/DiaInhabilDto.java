package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.DiaInhabil;
import java.time.LocalDate;

public record DiaInhabilDto(
        @JsonProperty("id_dia_inhabil") Long idDiaInhabil,
        @JsonProperty("id_calendario") Long idCalendario,
        @JsonProperty("fec_inhabil") LocalDate fecInhabil,
        @JsonProperty("des_motivo") String desMotivo,
        @JsonProperty("num_version_registro") Integer numVersionRegistro,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static DiaInhabilDto de(DiaInhabil e) {
        return new DiaInhabilDto(e.getId(), e.getIdCalendario(), e.getFecInhabil(), e.getDesMotivo(), e.getNumVersionRegistro(), e.getIndActivo());
    }
}
