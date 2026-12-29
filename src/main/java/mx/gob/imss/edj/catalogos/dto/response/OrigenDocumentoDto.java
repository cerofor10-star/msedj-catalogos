package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.OrigenDocumento;

public record OrigenDocumentoDto(
        @JsonProperty("id_origen_documento") Long idOrigenDocumento,
        @JsonProperty("cve_origen_documento") String cveOrigenDocumento,
        @JsonProperty("des_origen_documento") String desOrigenDocumento,
        @JsonProperty("num_orden") Short numOrden,
        @JsonProperty("num_version_registro") Integer numVersionRegistro,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static OrigenDocumentoDto de(OrigenDocumento e) {
        return new OrigenDocumentoDto(e.getId(), e.getCveOrigenDocumento(), e.getDesOrigenDocumento(), e.getNumOrden(), e.getNumVersionRegistro(), e.getIndActivo());
    }
}
