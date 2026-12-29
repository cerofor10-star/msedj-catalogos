package mx.gob.imss.edj.catalogos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record OrigenDocumentoRequest(
        @JsonProperty("cve_origen_documento") @NotBlank @Size(max = 30) String cveOrigenDocumento,
        @JsonProperty("des_origen_documento") @NotBlank @Size(max = 200) String desOrigenDocumento,
        @JsonProperty("num_orden") Short numOrden,
        @JsonProperty("num_version_registro") Integer numVersionRegistro) {
}
