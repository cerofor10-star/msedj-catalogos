package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.ModeloProcesal;
import java.time.LocalDate;

public record ModeloProcesalDto(
        @JsonProperty("id_modelo_procesal") Long idModeloProcesal,
        @JsonProperty("cve_modelo") String cveModelo,
        @JsonProperty("nom_modelo") String nomModelo,
        @JsonProperty("id_materia") Long idMateria,
        @JsonProperty("id_participacion_imss") Long idParticipacionImss,
        @JsonProperty("fec_vigencia_inicio") LocalDate fecVigenciaInicio,
        @JsonProperty("fec_vigencia_fin") LocalDate fecVigenciaFin,
        @JsonProperty("des_motivo_baja") String desMotivoBaja,
        @JsonProperty("num_version_registro") Integer numVersionRegistro,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static ModeloProcesalDto de(ModeloProcesal e) {
        return new ModeloProcesalDto(e.getId(), e.getCveModelo(), e.getNomModelo(), e.getIdMateria(), e.getIdParticipacionImss(), e.getFecVigenciaInicio(), e.getFecVigenciaFin(), e.getDesMotivoBaja(), e.getNumVersionRegistro(), e.getIndActivo());
    }
}
