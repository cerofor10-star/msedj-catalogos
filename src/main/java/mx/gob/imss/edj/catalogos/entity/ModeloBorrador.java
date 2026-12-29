package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.hibernate.annotations.Immutable;
import jakarta.persistence.Version;
import java.time.LocalDate;
import java.util.Map;

/** Tabla edjbdds.edjc_modelo_borrador. */
@Entity
@Immutable
@Table(name = "edjc_modelo_borrador")
@AttributeOverride(name = "id", column = @Column(name = "id_modelo_borrador"))
@Getter
@Setter
public class ModeloBorrador extends EntidadCatalogo {

    @Column(name = "id_modelo_procesal")
    private Long idModeloProcesal;

    @Column(name = "id_modelo_version_base")
    private Long idModeloVersionBase;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "des_contenido")
    private Map<String, Object> desContenido;

    @Column(name = "fec_vigencia_inicio_propuesta")
    private LocalDate fecVigenciaInicioPropuesta;

    @Column(name = "fec_vigencia_fin_propuesta")
    private LocalDate fecVigenciaFinPropuesta;

    @Column(name = "tip_estado", length = 30)
    private String tipEstado;

    @Column(name = "id_modelo_version_publicada")
    private Long idModeloVersionPublicada;

    @Column(name = "des_motivo_baja", length = 500)
    private String desMotivoBaja;

    @Version
    @Column(name = "num_version_registro")
    private Integer numVersionRegistro;
}
