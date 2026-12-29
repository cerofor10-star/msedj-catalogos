package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.util.LinkedHashMap;
import jakarta.persistence.Version;
import java.util.Map;

/** Tabla edjbdds.edjc_catalogo_item. */
@Entity
@Table(name = "edjc_catalogo_item")
@AttributeOverride(name = "id", column = @Column(name = "id_catalogo_item"))
@Getter
@Setter
public class CatalogoItem extends EntidadCatalogo {

    @Column(name = "id_catalogo")
    private Long idCatalogo;

    @Column(name = "cve_catalogo", length = 30)
    private String cveCatalogo;

    @Column(name = "cve_item", length = 50)
    private String cveItem;

    @Column(name = "des_item", length = 300)
    private String desItem;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "des_atributos")
    private Map<String, Object> desAtributos = new LinkedHashMap<>();

    @Column(name = "num_orden")
    private Short numOrden = (short) 0;

    @Version
    @Column(name = "num_version_registro")
    private Integer numVersionRegistro = 1;
}
