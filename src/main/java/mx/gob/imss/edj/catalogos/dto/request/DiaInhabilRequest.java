package mx.gob.imss.edj.catalogos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record DiaInhabilRequest(
        @JsonProperty("id_calendario") @NotNull Long idCalendario,
        @JsonProperty("fec_inhabil") @NotNull LocalDate fecInhabil,
        @JsonProperty("des_motivo") @Size(max = 200) String desMotivo,
        @JsonProperty("num_version_registro") Integer numVersionRegistro) {
}
