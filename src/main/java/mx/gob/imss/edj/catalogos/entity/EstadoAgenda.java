package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Version;

/** Tabla edjbdds.edjc_estado_agenda. */
@Entity
@Table(name = "edjc_estado_agenda")
@AttributeOverride(name = "id", column = @Column(name = "id_estado_agenda"))
@Getter
@Setter
public class EstadoAgenda extends EntidadCatalogo {

    @Column(name = "cve_estado_agenda", length = 30)
    private String cveEstadoAgenda;

    @Column(name = "des_estado_agenda", length = 200)
    private String desEstadoAgenda;

    @Column(name = "ind_estado_final")
    private Boolean indEstadoFinal = Boolean.FALSE;

    @Column(name = "num_orden")
    private Short numOrden = (short) 0;

    @Version
    @Column(name = "num_version_registro")
    private Integer numVersionRegistro = 1;
}
