package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.ModeloBorrador;
import java.time.LocalDate;
import java.util.Map;

public record ModeloBorradorDto(
        @JsonProperty("id_modelo_borrador") Long idModeloBorrador,
        @JsonProperty("id_modelo_procesal") Long idModeloProcesal,
        @JsonProperty("id_modelo_version_base") Long idModeloVersionBase,
        @JsonProperty("des_contenido") Map<String, Object> desContenido,
        @JsonProperty("fec_vigencia_inicio_propuesta") LocalDate fecVigenciaInicioPropuesta,
        @JsonProperty("fec_vigencia_fin_propuesta") LocalDate fecVigenciaFinPropuesta,
        @JsonProperty("tip_estado") String tipEstado,
        @JsonProperty("id_modelo_version_publicada") Long idModeloVersionPublicada,
        @JsonProperty("des_motivo_baja") String desMotivoBaja,
        @JsonProperty("num_version_registro") Integer numVersionRegistro,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static ModeloBorradorDto de(ModeloBorrador e) {
        return new ModeloBorradorDto(e.getId(), e.getIdModeloProcesal(), e.getIdModeloVersionBase(), e.getDesContenido(), e.getFecVigenciaInicioPropuesta(), e.getFecVigenciaFinPropuesta(), e.getTipEstado(), e.getIdModeloVersionPublicada(), e.getDesMotivoBaja(), e.getNumVersionRegistro(), e.getIndActivo());
    }
}
