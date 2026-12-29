package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Version;

/** Tabla edjbdds.edjc_modalidad_agenda. */
@Entity
@Table(name = "edjc_modalidad_agenda")
@AttributeOverride(name = "id", column = @Column(name = "id_modalidad_agenda"))
@Getter
@Setter
public class ModalidadAgenda extends EntidadCatalogo {

    @Column(name = "cve_modalidad", length = 30)
    private String cveModalidad;

    @Column(name = "des_modalidad", length = 200)
    private String desModalidad;

    @Column(name = "num_orden")
    private Short numOrden = (short) 0;

    @Version
    @Column(name = "num_version_registro")
    private Integer numVersionRegistro = 1;
}
