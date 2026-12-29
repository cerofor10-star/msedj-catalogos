package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.Materia;

public record MateriaDto(
        @JsonProperty("id_materia") Long idMateria,
        @JsonProperty("cve_materia") String cveMateria,
        @JsonProperty("des_materia") String desMateria,
        @JsonProperty("num_orden") Short numOrden,
        @JsonProperty("num_version_registro") Integer numVersionRegistro,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static MateriaDto de(Materia e) {
        return new MateriaDto(e.getId(), e.getCveMateria(), e.getDesMateria(), e.getNumOrden(), e.getNumVersionRegistro(), e.getIndActivo());
    }
}
