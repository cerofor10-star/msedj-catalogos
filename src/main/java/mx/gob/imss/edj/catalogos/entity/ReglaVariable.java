package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Immutable;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Tabla edjbdds.edjc_regla_variable. */
@Entity
@Immutable
@Table(name = "edjc_regla_variable")
@AttributeOverride(name = "id", column = @Column(name = "id_regla_variable"))
@Getter
@Setter
public class ReglaVariable extends EntidadCatalogo {

    @Column(name = "id_variable")
    private Long idVariable;

    @Column(name = "id_modelo_version")
    private Long idModeloVersion;

    @Column(name = "tip_variable", length = 30)
    private String tipVariable;

    @Column(name = "tip_regla", length = 30)
    private String tipRegla;

    @Column(name = "num_referencia", precision = 18, scale = 4)
    private BigDecimal numReferencia;

    @Column(name = "id_variable_referencia")
    private Long idVariableReferencia;

    @Column(name = "des_valor_referencia", length = 200)
    private String desValorReferencia;

    @Column(name = "des_mensaje", length = 300)
    private String desMensaje;

    @Column(name = "fec_vigencia_inicio")
    private LocalDate fecVigenciaInicio;

    @Column(name = "fec_vigencia_fin")
    private LocalDate fecVigenciaFin;
}
