package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Version;

/** Tabla edjbdds.edjc_catalogo_campo. */
@Entity
@Table(name = "edjc_catalogo_campo")
@AttributeOverride(name = "id", column = @Column(name = "id_catalogo_campo"))
@Getter
@Setter
public class CatalogoCampo extends EntidadCatalogo {

    @Column(name = "id_catalogo")
    private Long idCatalogo;

    @Column(name = "nom_campo", length = 60)
    private String nomCampo;

    @Column(name = "tip_dato", length = 30)
    private String tipDato;

    @Column(name = "ind_campo_base")
    private Boolean indCampoBase = Boolean.FALSE;

    @Column(name = "ind_obligatorio")
    private Boolean indObligatorio = Boolean.FALSE;

    @Column(name = "ind_clave_defecto")
    private Boolean indClaveDefecto = Boolean.FALSE;

    @Column(name = "ind_visible_defecto")
    private Boolean indVisibleDefecto = Boolean.FALSE;

    @Column(name = "num_orden")
    private Short numOrden = (short) 0;

    @Version
    @Column(name = "num_version_registro")
    private Integer numVersionRegistro = 1;
}
