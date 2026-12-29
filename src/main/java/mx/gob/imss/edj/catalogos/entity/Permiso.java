package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/** Tabla edjbdds.edjc_permiso. */
@Entity
@Table(name = "edjc_permiso")
@AttributeOverride(name = "id", column = @Column(name = "id_permiso"))
@Getter
@Setter
public class Permiso extends EntidadCatalogo {

    @Column(name = "cve_permiso", length = 30)
    private String cvePermiso;

    @Column(name = "des_permiso", length = 200)
    private String desPermiso;

    @Column(name = "num_orden")
    private Short numOrden = (short) 0;
}
