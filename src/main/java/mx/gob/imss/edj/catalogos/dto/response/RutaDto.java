package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.Ruta;
import java.time.LocalDate;
import java.util.UUID;

public record RutaDto(
        @JsonProperty("id_ruta") Long idRuta,
        @JsonProperty("id_etapa_origen") Long idEtapaOrigen,
        @JsonProperty("id_modelo_version") Long idModeloVersion,
        @JsonProperty("cve_linaje") UUID cveLinaje,
        @JsonProperty("num_orden") Integer numOrden,
        @JsonProperty("tip_ruta") String tipRuta,
        @JsonProperty("tip_evaluacion") String tipEvaluacion,
        @JsonProperty("des_pregunta") String desPregunta,
        @JsonProperty("id_variable_evaluada") Long idVariableEvaluada,
        @JsonProperty("tip_variable_evaluada") String tipVariableEvaluada,
        @JsonProperty("tip_operador") String tipOperador,
        @JsonProperty("des_valor_comparacion") String desValorComparacion,
        @JsonProperty("id_etapa_destino") Long idEtapaDestino,
        @JsonProperty("id_modelo_destino") Long idModeloDestino,
        @JsonProperty("id_etapa_continuacion") Long idEtapaContinuacion,
        @JsonProperty("id_etapa_retorno") Long idEtapaRetorno,
        @JsonProperty("id_modelo_retorno") Long idModeloRetorno,
        @JsonProperty("cve_linaje_etapa_retorno") UUID cveLinajeEtapaRetorno,
        @JsonProperty("des_resultado") String desResultado,
        @JsonProperty("fec_vigencia_inicio") LocalDate fecVigenciaInicio,
        @JsonProperty("fec_vigencia_fin") LocalDate fecVigenciaFin,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static RutaDto de(Ruta e) {
        return new RutaDto(e.getId(), e.getIdEtapaOrigen(), e.getIdModeloVersion(), e.getCveLinaje(), e.getNumOrden(), e.getTipRuta(), e.getTipEvaluacion(), e.getDesPregunta(), e.getIdVariableEvaluada(), e.getTipVariableEvaluada(), e.getTipOperador(), e.getDesValorComparacion(), e.getIdEtapaDestino(), e.getIdModeloDestino(), e.getIdEtapaContinuacion(), e.getIdEtapaRetorno(), e.getIdModeloRetorno(), e.getCveLinajeEtapaRetorno(), e.getDesResultado(), e.getFecVigenciaInicio(), e.getFecVigenciaFin(), e.getIndActivo());
    }
}
