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
import java.time.LocalDate;
import java.time.OffsetDateTime;

/** Tabla edjbdds.edjc_modelo_version. */
@Entity
@Immutable
@Table(name = "edjc_modelo_version")
@AttributeOverride(name = "id", column = @Column(name = "id_modelo_version"))
@Getter
@Setter
public class ModeloVersion extends EntidadCatalogo {

    @Column(name = "id_modelo_procesal")
    private Long idModeloProcesal;

    @Column(name = "num_version")
    private Integer numVersion;

    @Column(name = "fec_vigencia_inicio")
    private LocalDate fecVigenciaInicio;

    @Column(name = "fec_vigencia_fin")
    private LocalDate fecVigenciaFin;

    @Column(name = "tip_estado", length = 30)
    private String tipEstado;

    @Column(name = "stp_publicacion")
    private OffsetDateTime stpPublicacion;

    @Column(name = "id_usuario_publica")
    private Long idUsuarioPublica;

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "des_huella_contenido", length = 64)
    private String desHuellaContenido;

    @Column(name = "stp_retiro")
    private OffsetDateTime stpRetiro;

    @Column(name = "id_usuario_retira")
    private Long idUsuarioRetira;

    @Column(name = "des_motivo_retiro", length = 500)
    private String desMotivoRetiro;
}
