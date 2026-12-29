package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.Variable;
import java.time.LocalDate;
import java.util.UUID;

public record VariableDto(
        @JsonProperty("id_variable") Long idVariable,
        @JsonProperty("id_etapa") Long idEtapa,
        @JsonProperty("id_modelo_version") Long idModeloVersion,
        @JsonProperty("cve_linaje") UUID cveLinaje,
        @JsonProperty("num_orden") Integer numOrden,
        @JsonProperty("nom_variable") String nomVariable,
        @JsonProperty("tip_variable") String tipVariable,
        @JsonProperty("ind_obligatoria") Boolean indObligatoria,
        @JsonProperty("ind_multiple") Boolean indMultiple,
        @JsonProperty("ind_permite_fecha_futura") Boolean indPermiteFechaFutura,
        @JsonProperty("id_catalogo") Long idCatalogo,
        @JsonProperty("id_campo_clave") Long idCampoClave,
        @JsonProperty("id_campo_visible") Long idCampoVisible,
        @JsonProperty("ind_extraccion_habilitada") Boolean indExtraccionHabilitada,
        @JsonProperty("id_variable_documento_origen") Long idVariableDocumentoOrigen,
        @JsonProperty("tip_variable_origen") String tipVariableOrigen,
        @JsonProperty("des_instrucciones_extraccion") String desInstruccionesExtraccion,
        @JsonProperty("fec_vigencia_inicio") LocalDate fecVigenciaInicio,
        @JsonProperty("fec_vigencia_fin") LocalDate fecVigenciaFin,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static VariableDto de(Variable e) {
        return new VariableDto(e.getId(), e.getIdEtapa(), e.getIdModeloVersion(), e.getCveLinaje(), e.getNumOrden(), e.getNomVariable(), e.getTipVariable(), e.getIndObligatoria(), e.getIndMultiple(), e.getIndPermiteFechaFutura(), e.getIdCatalogo(), e.getIdCampoClave(), e.getIdCampoVisible(), e.getIndExtraccionHabilitada(), e.getIdVariableDocumentoOrigen(), e.getTipVariableOrigen(), e.getDesInstruccionesExtraccion(), e.getFecVigenciaInicio(), e.getFecVigenciaFin(), e.getIndActivo());
    }
}
