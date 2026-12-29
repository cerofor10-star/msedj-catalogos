package mx.gob.imss.edj.catalogos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CalendarioRequest(
        @JsonProperty("cve_calendario") @NotBlank @Size(max = 30) String cveCalendario,
        @JsonProperty("nom_calendario") @NotBlank @Size(max = 200) String nomCalendario,
        @JsonProperty("id_catalogo_item_autoridad") Long idCatalogoItemAutoridad,
        @JsonProperty("des_jurisdiccion") @Size(max = 200) String desJurisdiccion,
        @JsonProperty("ind_excluye_fin_semana") Boolean indExcluyeFinSemana,
        @JsonProperty("num_version_registro") Integer numVersionRegistro) {
}
