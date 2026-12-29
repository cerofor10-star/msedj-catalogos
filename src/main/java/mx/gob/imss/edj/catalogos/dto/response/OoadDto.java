package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.Ooad;

public record OoadDto(
        @JsonProperty("id_ooad") Long idOoad,
        @JsonProperty("cve_ooad") String cveOoad,
        @JsonProperty("nom_ooad") String nomOoad,
        @JsonProperty("ind_nivel_central") Boolean indNivelCentral,
        @JsonProperty("num_version_registro") Integer numVersionRegistro,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static OoadDto de(Ooad e) {
        return new OoadDto(e.getId(), e.getCveOoad(), e.getNomOoad(), e.getIndNivelCentral(), e.getNumVersionRegistro(), e.getIndActivo());
    }
}
