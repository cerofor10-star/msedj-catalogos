package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Version;

/** Tabla edjbdds.edjc_catalogo. */
@Entity
@Table(name = "edjc_catalogo")
@AttributeOverride(name = "id", column = @Column(name = "id_catalogo"))
@Getter
@Setter
public class CatalogoGenerico extends EntidadCatalogo {

    @Column(name = "cve_catalogo", length = 30)
    private String cveCatalogo;

    @Column(name = "nom_catalogo", length = 200)
    private String nomCatalogo;

    @Column(name = "des_catalogo", length = 500)
    private String desCatalogo;

    @Version
    @Column(name = "num_version_registro")
    private Integer numVersionRegistro = 1;
}
