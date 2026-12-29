package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Version;

/** Tabla edjbdds.edjc_origen_documento. */
@Entity
@Table(name = "edjc_origen_documento")
@AttributeOverride(name = "id", column = @Column(name = "id_origen_documento"))
@Getter
@Setter
public class OrigenDocumento extends EntidadCatalogo {

    @Column(name = "cve_origen_documento", length = 30)
    private String cveOrigenDocumento;

    @Column(name = "des_origen_documento", length = 200)
    private String desOrigenDocumento;

    @Column(name = "num_orden")
    private Short numOrden = (short) 0;

    @Version
    @Column(name = "num_version_registro")
    private Integer numVersionRegistro = 1;
}
