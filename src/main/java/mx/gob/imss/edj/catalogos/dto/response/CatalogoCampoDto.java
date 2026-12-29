package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.CatalogoCampo;

public record CatalogoCampoDto(
        @JsonProperty("id_catalogo_campo") Long idCatalogoCampo,
        @JsonProperty("id_catalogo") Long idCatalogo,
        @JsonProperty("nom_campo") String nomCampo,
        @JsonProperty("tip_dato") String tipDato,
        @JsonProperty("ind_campo_base") Boolean indCampoBase,
        @JsonProperty("ind_obligatorio") Boolean indObligatorio,
        @JsonProperty("ind_clave_defecto") Boolean indClaveDefecto,
        @JsonProperty("ind_visible_defecto") Boolean indVisibleDefecto,
        @JsonProperty("num_orden") Short numOrden,
        @JsonProperty("num_version_registro") Integer numVersionRegistro,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static CatalogoCampoDto de(CatalogoCampo e) {
        return new CatalogoCampoDto(e.getId(), e.getIdCatalogo(), e.getNomCampo(), e.getTipDato(), e.getIndCampoBase(), e.getIndObligatorio(), e.getIndClaveDefecto(), e.getIndVisibleDefecto(), e.getNumOrden(), e.getNumVersionRegistro(), e.getIndActivo());
    }
}
