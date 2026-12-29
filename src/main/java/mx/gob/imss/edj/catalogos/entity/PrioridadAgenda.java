package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Version;

/** Tabla edjbdds.edjc_prioridad_agenda. */
@Entity
@Table(name = "edjc_prioridad_agenda")
@AttributeOverride(name = "id", column = @Column(name = "id_prioridad_agenda"))
@Getter
@Setter
public class PrioridadAgenda extends EntidadCatalogo {

    @Column(name = "cve_prioridad", length = 30)
    private String cvePrioridad;

    @Column(name = "des_prioridad", length = 200)
    private String desPrioridad;

    @Column(name = "num_orden")
    private Short numOrden = (short) 0;

    @Version
    @Column(name = "num_version_registro")
    private Integer numVersionRegistro = 1;
}
