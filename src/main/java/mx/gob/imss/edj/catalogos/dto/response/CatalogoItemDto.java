package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.CatalogoItem;
import java.util.Map;

public record CatalogoItemDto(
        @JsonProperty("id_catalogo_item") Long idCatalogoItem,
        @JsonProperty("id_catalogo") Long idCatalogo,
        @JsonProperty("cve_catalogo") String cveCatalogo,
        @JsonProperty("cve_item") String cveItem,
        @JsonProperty("des_item") String desItem,
        @JsonProperty("des_atributos") Map<String, Object> desAtributos,
        @JsonProperty("num_orden") Short numOrden,
        @JsonProperty("num_version_registro") Integer numVersionRegistro,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static CatalogoItemDto de(CatalogoItem e) {
        return new CatalogoItemDto(e.getId(), e.getIdCatalogo(), e.getCveCatalogo(), e.getCveItem(), e.getDesItem(), e.getDesAtributos(), e.getNumOrden(), e.getNumVersionRegistro(), e.getIndActivo());
    }
}
