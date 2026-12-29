package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.ModeloVersion;
import java.time.LocalDate;
import java.time.OffsetDateTime;

public record ModeloVersionDto(
        @JsonProperty("id_modelo_version") Long idModeloVersion,
        @JsonProperty("id_modelo_procesal") Long idModeloProcesal,
        @JsonProperty("num_version") Integer numVersion,
        @JsonProperty("fec_vigencia_inicio") LocalDate fecVigenciaInicio,
        @JsonProperty("fec_vigencia_fin") LocalDate fecVigenciaFin,
        @JsonProperty("tip_estado") String tipEstado,
        @JsonProperty("stp_publicacion") OffsetDateTime stpPublicacion,
        @JsonProperty("id_usuario_publica") Long idUsuarioPublica,
        @JsonProperty("des_huella_contenido") String desHuellaContenido,
        @JsonProperty("stp_retiro") OffsetDateTime stpRetiro,
        @JsonProperty("id_usuario_retira") Long idUsuarioRetira,
        @JsonProperty("des_motivo_retiro") String desMotivoRetiro,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static ModeloVersionDto de(ModeloVersion e) {
        return new ModeloVersionDto(e.getId(), e.getIdModeloProcesal(), e.getNumVersion(), e.getFecVigenciaInicio(), e.getFecVigenciaFin(), e.getTipEstado(), e.getStpPublicacion(), e.getIdUsuarioPublica(), e.getDesHuellaContenido(), e.getStpRetiro(), e.getIdUsuarioRetira(), e.getDesMotivoRetiro(), e.getIndActivo());
    }
}
