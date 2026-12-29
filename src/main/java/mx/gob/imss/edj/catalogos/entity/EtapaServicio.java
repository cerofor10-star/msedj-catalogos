package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Immutable;
import java.time.LocalDate;

/** Tabla edjbdds.edjc_etapa_servicio. */
@Entity
@Immutable
@Table(name = "edjc_etapa_servicio")
@AttributeOverride(name = "id", column = @Column(name = "id_etapa_servicio"))
@Getter
@Setter
public class EtapaServicio extends EntidadCatalogo {

    @Column(name = "id_etapa")
    private Long idEtapa;

    @Column(name = "id_servicio_institucional")
    private Long idServicioInstitucional;

    @Column(name = "fec_vigencia_inicio")
    private LocalDate fecVigenciaInicio;

    @Column(name = "fec_vigencia_fin")
    private LocalDate fecVigenciaFin;
}
