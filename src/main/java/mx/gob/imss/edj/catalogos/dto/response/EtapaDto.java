package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.Etapa;
import java.time.LocalDate;
import java.util.UUID;

public record EtapaDto(
        @JsonProperty("id_etapa") Long idEtapa,
        @JsonProperty("id_modelo_version") Long idModeloVersion,
        @JsonProperty("id_modelo_procesal") Long idModeloProcesal,
        @JsonProperty("cve_linaje") UUID cveLinaje,
        @JsonProperty("num_orden") Integer numOrden,
        @JsonProperty("nom_etapa") String nomEtapa,
        @JsonProperty("id_rol_responsable") Long idRolResponsable,
        @JsonProperty("ind_permite_edicion") Boolean indPermiteEdicion,
        @JsonProperty("ind_permite_baja_valor") Boolean indPermiteBajaValor,
        @JsonProperty("ind_permite_reapertura") Boolean indPermiteReapertura,
        @JsonProperty("fec_vigencia_inicio") LocalDate fecVigenciaInicio,
        @JsonProperty("fec_vigencia_fin") LocalDate fecVigenciaFin,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static EtapaDto de(Etapa e) {
        return new EtapaDto(e.getId(), e.getIdModeloVersion(), e.getIdModeloProcesal(), e.getCveLinaje(), e.getNumOrden(), e.getNomEtapa(), e.getIdRolResponsable(), e.getIndPermiteEdicion(), e.getIndPermiteBajaValor(), e.getIndPermiteReapertura(), e.getFecVigenciaInicio(), e.getFecVigenciaFin(), e.getIndActivo());
    }
}
