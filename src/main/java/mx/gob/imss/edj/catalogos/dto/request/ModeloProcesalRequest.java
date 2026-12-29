package mx.gob.imss.edj.catalogos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record ModeloProcesalRequest(
        @JsonProperty("cve_modelo") @NotBlank @Size(max = 50) String cveModelo,
        @JsonProperty("nom_modelo") @NotBlank @Size(max = 200) String nomModelo,
        @JsonProperty("id_materia") @NotNull Long idMateria,
        @JsonProperty("id_participacion_imss") @NotNull Long idParticipacionImss,
        @JsonProperty("fec_vigencia_inicio") @NotNull LocalDate fecVigenciaInicio,
        @JsonProperty("fec_vigencia_fin") LocalDate fecVigenciaFin,
        @JsonProperty("num_version_registro") Integer numVersionRegistro) {
}
