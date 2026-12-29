package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.RolPermiso;

public record RolPermisoDto(
        @JsonProperty("id_rol_permiso") Long idRolPermiso,
        @JsonProperty("id_rol") Long idRol,
        @JsonProperty("id_permiso") Long idPermiso,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static RolPermisoDto de(RolPermiso e) {
        return new RolPermisoDto(e.getId(), e.getIdRol(), e.getIdPermiso(), e.getIndActivo());
    }
}
