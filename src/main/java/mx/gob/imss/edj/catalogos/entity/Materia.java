package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Version;

/** Tabla edjbdds.edjc_materia. */
@Entity
@Table(name = "edjc_materia")
@AttributeOverride(name = "id", column = @Column(name = "id_materia"))
@Getter
@Setter
public class Materia extends EntidadCatalogo {

    @Column(name = "cve_materia", length = 30)
    private String cveMateria;

    @Column(name = "des_materia", length = 200)
    private String desMateria;

    @Column(name = "num_orden")
    private Short numOrden = (short) 0;

    @Version
    @Column(name = "num_version_registro")
    private Integer numVersionRegistro = 1;
}
