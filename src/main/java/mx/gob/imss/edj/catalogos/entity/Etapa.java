package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Immutable;
import java.time.LocalDate;
import java.util.UUID;

/** Tabla edjbdds.edjc_etapa. */
@Entity
@Immutable
@Table(name = "edjc_etapa")
@AttributeOverride(name = "id", column = @Column(name = "id_etapa"))
@Getter
@Setter
public class Etapa extends EntidadCatalogo {

    @Column(name = "id_modelo_version")
    private Long idModeloVersion;

    @Column(name = "id_modelo_procesal")
    private Long idModeloProcesal;

    @Column(name = "cve_linaje")
    private UUID cveLinaje;

    @Column(name = "num_orden")
    private Integer numOrden;

    @Column(name = "nom_etapa", length = 200)
    private String nomEtapa;

    @Column(name = "id_rol_responsable")
    private Long idRolResponsable;

    @Column(name = "ind_permite_edicion")
    private Boolean indPermiteEdicion;

    @Column(name = "ind_permite_baja_valor")
    private Boolean indPermiteBajaValor;

    @Column(name = "ind_permite_reapertura")
    private Boolean indPermiteReapertura;

    @Column(name = "fec_vigencia_inicio")
    private LocalDate fecVigenciaInicio;

    @Column(name = "fec_vigencia_fin")
    private LocalDate fecVigenciaFin;
}
