package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/** Tabla edjbdds.edjc_rol. */
@Entity
@Table(name = "edjc_rol")
@AttributeOverride(name = "id", column = @Column(name = "id_rol"))
@Getter
@Setter
public class Rol extends EntidadCatalogo {

    @Column(name = "cve_rol", length = 30)
    private String cveRol;

    @Column(name = "des_rol", length = 200)
    private String desRol;

    @Column(name = "ind_ambito_nacional")
    private Boolean indAmbitoNacional = Boolean.FALSE;

    @Column(name = "num_orden")
    private Short numOrden = (short) 0;
}
