package mx.gob.imss.edj.catalogos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.Map;

public record CatalogoItemRequest(
        @JsonProperty("id_catalogo") @NotNull Long idCatalogo,
        @JsonProperty("cve_item") @NotBlank @Size(max = 50) String cveItem,
        @JsonProperty("des_item") @NotBlank @Size(max = 300) String desItem,
        @JsonProperty("des_atributos") Map<String, Object> desAtributos,
        @JsonProperty("num_orden") Short numOrden,
        @JsonProperty("num_version_registro") Integer numVersionRegistro) {
}
