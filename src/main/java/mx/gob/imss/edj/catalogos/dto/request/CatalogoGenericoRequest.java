package mx.gob.imss.edj.catalogos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CatalogoGenericoRequest(
        @JsonProperty("cve_catalogo") @NotBlank @Size(max = 30) String cveCatalogo,
        @JsonProperty("nom_catalogo") @NotBlank @Size(max = 200) String nomCatalogo,
        @JsonProperty("des_catalogo") @Size(max = 500) String desCatalogo,
        @JsonProperty("num_version_registro") Integer numVersionRegistro) {
}
