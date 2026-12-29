package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Version;

/** Tabla edjbdds.edjc_servicio_institucional. */
@Entity
@Table(name = "edjc_servicio_institucional")
@AttributeOverride(name = "id", column = @Column(name = "id_servicio_institucional"))
@Getter
@Setter
public class ServicioInstitucional extends EntidadCatalogo {

    @Column(name = "cve_servicio", length = 30)
    private String cveServicio;

    @Column(name = "des_servicio", length = 200)
    private String desServicio;

    @Column(name = "num_orden")
    private Short numOrden = (short) 0;

    @Version
    @Column(name = "num_version_registro")
    private Integer numVersionRegistro = 1;
}
