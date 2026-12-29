package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.CatalogoGenerico;

public record CatalogoGenericoDto(
        @JsonProperty("id_catalogo") Long idCatalogo,
        @JsonProperty("cve_catalogo") String cveCatalogo,
        @JsonProperty("nom_catalogo") String nomCatalogo,
        @JsonProperty("des_catalogo") String desCatalogo,
        @JsonProperty("num_version_registro") Integer numVersionRegistro,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static CatalogoGenericoDto de(CatalogoGenerico e) {
        return new CatalogoGenericoDto(e.getId(), e.getCveCatalogo(), e.getNomCatalogo(), e.getDesCatalogo(), e.getNumVersionRegistro(), e.getIndActivo());
    }
}
