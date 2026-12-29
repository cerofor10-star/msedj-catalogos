package mx.gob.imss.edj.catalogos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CatalogoCampoRequest(
        @JsonProperty("id_catalogo") @NotNull Long idCatalogo,
        @JsonProperty("nom_campo") @NotBlank @Size(max = 60) String nomCampo,
        @JsonProperty("tip_dato") @NotBlank @Size(max = 30) String tipDato,
        @JsonProperty("ind_campo_base") Boolean indCampoBase,
        @JsonProperty("ind_obligatorio") Boolean indObligatorio,
        @JsonProperty("ind_clave_defecto") Boolean indClaveDefecto,
        @JsonProperty("ind_visible_defecto") Boolean indVisibleDefecto,
        @JsonProperty("num_orden") Short numOrden,
        @JsonProperty("num_version_registro") Integer numVersionRegistro) {
}
