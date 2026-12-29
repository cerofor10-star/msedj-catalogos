package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.Calendario;

public record CalendarioDto(
        @JsonProperty("id_calendario") Long idCalendario,
        @JsonProperty("cve_calendario") String cveCalendario,
        @JsonProperty("nom_calendario") String nomCalendario,
        @JsonProperty("id_catalogo_item_autoridad") Long idCatalogoItemAutoridad,
        @JsonProperty("cve_catalogo_autoridad") String cveCatalogoAutoridad,
        @JsonProperty("des_jurisdiccion") String desJurisdiccion,
        @JsonProperty("ind_excluye_fin_semana") Boolean indExcluyeFinSemana,
        @JsonProperty("num_version_registro") Integer numVersionRegistro,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static CalendarioDto de(Calendario e) {
        return new CalendarioDto(e.getId(), e.getCveCalendario(), e.getNomCalendario(), e.getIdCatalogoItemAutoridad(), e.getCveCatalogoAutoridad(), e.getDesJurisdiccion(), e.getIndExcluyeFinSemana(), e.getNumVersionRegistro(), e.getIndActivo());
    }
}
