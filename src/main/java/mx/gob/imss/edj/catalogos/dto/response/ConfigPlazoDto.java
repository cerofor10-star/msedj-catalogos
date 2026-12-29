package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.ConfigPlazo;

public record ConfigPlazoDto(
        @JsonProperty("id_config_plazo") Long idConfigPlazo,
        @JsonProperty("id_variable") Long idVariable,
        @JsonProperty("tip_variable") String tipVariable,
        @JsonProperty("id_modelo_version") Long idModeloVersion,
        @JsonProperty("num_dias") Integer numDias,
        @JsonProperty("tip_dias") String tipDias,
        @JsonProperty("id_calendario") Long idCalendario,
        @JsonProperty("ind_cuenta_mismo_dia") Boolean indCuentaMismoDia,
        @JsonProperty("num_dias_alerta") Integer numDiasAlerta,
        @JsonProperty("tip_accion_vencimiento") String tipAccionVencimiento,
        @JsonProperty("id_etapa_cumplimiento") Long idEtapaCumplimiento,
        @JsonProperty("id_variable_cumplimiento") Long idVariableCumplimiento,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static ConfigPlazoDto de(ConfigPlazo e) {
        return new ConfigPlazoDto(e.getId(), e.getIdVariable(), e.getTipVariable(), e.getIdModeloVersion(), e.getNumDias(), e.getTipDias(), e.getIdCalendario(), e.getIndCuentaMismoDia(), e.getNumDiasAlerta(), e.getTipAccionVencimiento(), e.getIdEtapaCumplimiento(), e.getIdVariableCumplimiento(), e.getIndActivo());
    }
}
