package mx.gob.imss.edj.catalogos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import mx.gob.imss.edj.catalogos.entity.EtapaServicio;
import java.time.LocalDate;

public record EtapaServicioDto(
        @JsonProperty("id_etapa_servicio") Long idEtapaServicio,
        @JsonProperty("id_etapa") Long idEtapa,
        @JsonProperty("id_servicio_institucional") Long idServicioInstitucional,
        @JsonProperty("fec_vigencia_inicio") LocalDate fecVigenciaInicio,
        @JsonProperty("fec_vigencia_fin") LocalDate fecVigenciaFin,
        @JsonProperty("ind_activo") Boolean indActivo) {

    public static EtapaServicioDto de(EtapaServicio e) {
        return new EtapaServicioDto(e.getId(), e.getIdEtapa(), e.getIdServicioInstitucional(), e.getFecVigenciaInicio(), e.getFecVigenciaFin(), e.getIndActivo());
    }
}
