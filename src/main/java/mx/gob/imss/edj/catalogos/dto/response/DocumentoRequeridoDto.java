package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.DocumentoRequerido;
import java.time.LocalDate;
import java.util.UUID;

public record DocumentoRequeridoDto(
        @JsonProperty("id_documento_requerido") Long idDocumentoRequerido,
        @JsonProperty("id_etapa") Long idEtapa,
        @JsonProperty("cve_linaje") UUID cveLinaje,
        @JsonProperty("num_orden") Integer numOrden,
        @JsonProperty("nom_documento") String nomDocumento,
        @JsonProperty("id_origen_documento") Long idOrigenDocumento,
        @JsonProperty("des_formatos_permitidos") String desFormatosPermitidos,
        @JsonProperty("id_rol_responsable") Long idRolResponsable,
        @JsonProperty("des_momento_procesal") String desMomentoProcesal,
        @JsonProperty("ind_obligatorio") Boolean indObligatorio,
        @JsonProperty("fec_vigencia_inicio") LocalDate fecVigenciaInicio,
        @JsonProperty("fec_vigencia_fin") LocalDate fecVigenciaFin,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static DocumentoRequeridoDto de(DocumentoRequerido e) {
        return new DocumentoRequeridoDto(e.getId(), e.getIdEtapa(), e.getCveLinaje(), e.getNumOrden(), e.getNomDocumento(), e.getIdOrigenDocumento(), e.getDesFormatosPermitidos(), e.getIdRolResponsable(), e.getDesMomentoProcesal(), e.getIndObligatorio(), e.getFecVigenciaInicio(), e.getFecVigenciaFin(), e.getIndActivo());
    }
}
