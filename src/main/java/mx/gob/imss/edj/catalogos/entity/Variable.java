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

/** Tabla edjbdds.edjc_variable. */
@Entity
@Immutable
@Table(name = "edjc_variable")
@AttributeOverride(name = "id", column = @Column(name = "id_variable"))
@Getter
@Setter
public class Variable extends EntidadCatalogo {

    @Column(name = "id_etapa")
    private Long idEtapa;

    @Column(name = "id_modelo_version")
    private Long idModeloVersion;

    @Column(name = "cve_linaje")
    private UUID cveLinaje;

    @Column(name = "num_orden")
    private Integer numOrden;

    @Column(name = "nom_variable", length = 200)
    private String nomVariable;

    @Column(name = "tip_variable", length = 30)
    private String tipVariable;

    @Column(name = "ind_obligatoria")
    private Boolean indObligatoria;

    @Column(name = "ind_multiple")
    private Boolean indMultiple;

    @Column(name = "ind_permite_fecha_futura")
    private Boolean indPermiteFechaFutura;

    @Column(name = "id_catalogo")
    private Long idCatalogo;

    @Column(name = "id_campo_clave")
    private Long idCampoClave;

    @Column(name = "id_campo_visible")
    private Long idCampoVisible;

    @Column(name = "ind_extraccion_habilitada")
    private Boolean indExtraccionHabilitada;

    @Column(name = "id_variable_documento_origen")
    private Long idVariableDocumentoOrigen;

    @Column(name = "tip_variable_origen", length = 30)
    private String tipVariableOrigen;

    @Column(name = "des_instrucciones_extraccion", columnDefinition = "text")
    private String desInstruccionesExtraccion;

    @Column(name = "fec_vigencia_inicio")
    private LocalDate fecVigenciaInicio;

    @Column(name = "fec_vigencia_fin")
    private LocalDate fecVigenciaFin;
}
