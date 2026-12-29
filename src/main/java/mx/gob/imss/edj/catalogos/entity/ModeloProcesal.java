package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Version;
import java.time.LocalDate;

/** Tabla edjbdds.edjc_modelo_procesal. */
@Entity
@Table(name = "edjc_modelo_procesal")
@AttributeOverride(name = "id", column = @Column(name = "id_modelo_procesal"))
@Getter
@Setter
public class ModeloProcesal extends EntidadCatalogo {

    @Column(name = "cve_modelo", length = 50)
    private String cveModelo;

    @Column(name = "nom_modelo", length = 200)
    private String nomModelo;

    @Column(name = "id_materia")
    private Long idMateria;

    @Column(name = "id_participacion_imss")
    private Long idParticipacionImss;

    @Column(name = "fec_vigencia_inicio")
    private LocalDate fecVigenciaInicio;

    @Column(name = "fec_vigencia_fin")
    private LocalDate fecVigenciaFin;

    @Column(name = "des_motivo_baja", length = 500)
    private String desMotivoBaja;

    @Version
    @Column(name = "num_version_registro")
    private Integer numVersionRegistro = 1;
}
