package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Immutable;

/** Tabla edjbdds.edjc_config_plazo. */
@Entity
@Immutable
@Table(name = "edjc_config_plazo")
@AttributeOverride(name = "id", column = @Column(name = "id_config_plazo"))
@Getter
@Setter
public class ConfigPlazo extends EntidadCatalogo {

    @Column(name = "id_variable")
    private Long idVariable;

    @Column(name = "tip_variable", length = 30)
    private String tipVariable;

    @Column(name = "id_modelo_version")
    private Long idModeloVersion;

    @Column(name = "num_dias")
    private Integer numDias;

    @Column(name = "tip_dias", length = 30)
    private String tipDias;

    @Column(name = "id_calendario")
    private Long idCalendario;

    @Column(name = "ind_cuenta_mismo_dia")
    private Boolean indCuentaMismoDia;

    @Column(name = "num_dias_alerta")
    private Integer numDiasAlerta;

    @Column(name = "tip_accion_vencimiento", length = 30)
    private String tipAccionVencimiento;

    @Column(name = "id_etapa_cumplimiento")
    private Long idEtapaCumplimiento;

    @Column(name = "id_variable_cumplimiento")
    private Long idVariableCumplimiento;
}
