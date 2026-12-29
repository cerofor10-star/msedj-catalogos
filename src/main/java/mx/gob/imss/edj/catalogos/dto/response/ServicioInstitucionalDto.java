package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.ServicioInstitucional;

public record ServicioInstitucionalDto(
        @JsonProperty("id_servicio_institucional") Long idServicioInstitucional,
        @JsonProperty("cve_servicio") String cveServicio,
        @JsonProperty("des_servicio") String desServicio,
        @JsonProperty("num_orden") Short numOrden,
        @JsonProperty("num_version_registro") Integer numVersionRegistro,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static ServicioInstitucionalDto de(ServicioInstitucional e) {
        return new ServicioInstitucionalDto(e.getId(), e.getCveServicio(), e.getDesServicio(), e.getNumOrden(), e.getNumVersionRegistro(), e.getIndActivo());
    }
}
