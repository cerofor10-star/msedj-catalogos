package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.Rol;

public record RolDto(
        @JsonProperty("id_rol") Long idRol,
        @JsonProperty("cve_rol") String cveRol,
        @JsonProperty("des_rol") String desRol,
        @JsonProperty("ind_ambito_nacional") Boolean indAmbitoNacional,
        @JsonProperty("num_orden") Short numOrden,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static RolDto de(Rol e) {
        return new RolDto(e.getId(), e.getCveRol(), e.getDesRol(), e.getIndAmbitoNacional(), e.getNumOrden(), e.getIndActivo());
    }
}
