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

/** Tabla edjbdds.edjc_documento_requerido. */
@Entity
@Immutable
@Table(name = "edjc_documento_requerido")
@AttributeOverride(name = "id", column = @Column(name = "id_documento_requerido"))
@Getter
@Setter
public class DocumentoRequerido extends EntidadCatalogo {

    @Column(name = "id_etapa")
    private Long idEtapa;

    @Column(name = "cve_linaje")
    private UUID cveLinaje;

    @Column(name = "num_orden")
    private Integer numOrden;

    @Column(name = "nom_documento", length = 200)
    private String nomDocumento;

    @Column(name = "id_origen_documento")
    private Long idOrigenDocumento;

    @Column(name = "des_formatos_permitidos", length = 100)
    private String desFormatosPermitidos;

    @Column(name = "id_rol_responsable")
    private Long idRolResponsable;

    @Column(name = "des_momento_procesal", length = 200)
    private String desMomentoProcesal;

    @Column(name = "ind_obligatorio")
    private Boolean indObligatorio;

    @Column(name = "fec_vigencia_inicio")
    private LocalDate fecVigenciaInicio;

    @Column(name = "fec_vigencia_fin")
    private LocalDate fecVigenciaFin;
}
