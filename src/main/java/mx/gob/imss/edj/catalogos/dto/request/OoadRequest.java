package mx.gob.imss.edj.catalogos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record OoadRequest(
        @JsonProperty("cve_ooad") @NotBlank @Size(max = 30) String cveOoad,
        @JsonProperty("nom_ooad") @NotBlank @Size(max = 200) String nomOoad,
        @JsonProperty("ind_nivel_central") Boolean indNivelCentral,
        @JsonProperty("num_version_registro") Integer numVersionRegistro) {
}
