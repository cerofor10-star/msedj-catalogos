package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Version;
import java.time.LocalDate;

/** Tabla edjbdds.edjc_dia_inhabil. */
@Entity
@Table(name = "edjc_dia_inhabil")
@AttributeOverride(name = "id", column = @Column(name = "id_dia_inhabil"))
@Getter
@Setter
public class DiaInhabil extends EntidadCatalogo {

    @Column(name = "id_calendario")
    private Long idCalendario;

    @Column(name = "fec_inhabil")
    private LocalDate fecInhabil;

    @Column(name = "des_motivo", length = 200)
    private String desMotivo;

    @Version
    @Column(name = "num_version_registro")
    private Integer numVersionRegistro = 1;
}
