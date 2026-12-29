package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Version;

/** Tabla edjbdds.edjc_calendario. */
@Entity
@Table(name = "edjc_calendario")
@AttributeOverride(name = "id", column = @Column(name = "id_calendario"))
@Getter
@Setter
public class Calendario extends EntidadCatalogo {

    @Column(name = "cve_calendario", length = 30)
    private String cveCalendario;

    @Column(name = "nom_calendario", length = 200)
    private String nomCalendario;

    @Column(name = "id_catalogo_item_autoridad")
    private Long idCatalogoItemAutoridad;

    @Column(name = "cve_catalogo_autoridad", length = 30)
    private String cveCatalogoAutoridad;

    @Column(name = "des_jurisdiccion", length = 200)
    private String desJurisdiccion;

    @Column(name = "ind_excluye_fin_semana")
    private Boolean indExcluyeFinSemana = Boolean.TRUE;

    @Version
    @Column(name = "num_version_registro")
    private Integer numVersionRegistro = 1;
}
