package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Version;

/** Tabla edjbdds.edjc_participacion_imss. */
@Entity
@Table(name = "edjc_participacion_imss")
@AttributeOverride(name = "id", column = @Column(name = "id_participacion_imss"))
@Getter
@Setter
public class ParticipacionImss extends EntidadCatalogo {

    @Column(name = "cve_participacion", length = 30)
    private String cveParticipacion;

    @Column(name = "des_participacion", length = 200)
    private String desParticipacion;

    @Column(name = "num_orden")
    private Short numOrden = (short) 0;

    @Version
    @Column(name = "num_version_registro")
    private Integer numVersionRegistro = 1;
}
