package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Version;

/** Tabla edjbdds.edjc_ooad. */
@Entity
@Table(name = "edjc_ooad")
@AttributeOverride(name = "id", column = @Column(name = "id_ooad"))
@Getter
@Setter
public class Ooad extends EntidadCatalogo {

    @Column(name = "cve_ooad", length = 30)
    private String cveOoad;

    @Column(name = "nom_ooad", length = 200)
    private String nomOoad;

    @Column(name = "ind_nivel_central")
    private Boolean indNivelCentral = Boolean.FALSE;

    @Version
    @Column(name = "num_version_registro")
    private Integer numVersionRegistro = 1;
}
