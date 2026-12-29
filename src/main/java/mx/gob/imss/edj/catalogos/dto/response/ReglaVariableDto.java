package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.ReglaVariable;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ReglaVariableDto(
        @JsonProperty("id_regla_variable") Long idReglaVariable,
        @JsonProperty("id_variable") Long idVariable,
        @JsonProperty("id_modelo_version") Long idModeloVersion,
        @JsonProperty("tip_variable") String tipVariable,
        @JsonProperty("tip_regla") String tipRegla,
        @JsonProperty("num_referencia") BigDecimal numReferencia,
        @JsonProperty("id_variable_referencia") Long idVariableReferencia,
        @JsonProperty("des_valor_referencia") String desValorReferencia,
        @JsonProperty("des_mensaje") String desMensaje,
        @JsonProperty("fec_vigencia_inicio") LocalDate fecVigenciaInicio,
        @JsonProperty("fec_vigencia_fin") LocalDate fecVigenciaFin,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static ReglaVariableDto de(ReglaVariable e) {
        return new ReglaVariableDto(e.getId(), e.getIdVariable(), e.getIdModeloVersion(), e.getTipVariable(), e.getTipRegla(), e.getNumReferencia(), e.getIdVariableReferencia(), e.getDesValorReferencia(), e.getDesMensaje(), e.getFecVigenciaInicio(), e.getFecVigenciaFin(), e.getIndActivo());
    }
}
