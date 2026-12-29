package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.Permiso;

public record PermisoDto(
        @JsonProperty("id_permiso") Long idPermiso,
        @JsonProperty("cve_permiso") String cvePermiso,
        @JsonProperty("des_permiso") String desPermiso,
        @JsonProperty("num_orden") Short numOrden,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static PermisoDto de(Permiso e) {
        return new PermisoDto(e.getId(), e.getCvePermiso(), e.getDesPermiso(), e.getNumOrden(), e.getIndActivo());
    }
}
