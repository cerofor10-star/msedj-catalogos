package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/** Tabla edjbdds.edjc_rol_permiso. */
@Entity
@Table(name = "edjc_rol_permiso")
@AttributeOverride(name = "id", column = @Column(name = "id_rol_permiso"))
@Getter
@Setter
public class RolPermiso extends EntidadCatalogo {

    @Column(name = "id_rol")
    private Long idRol;

    @Column(name = "id_permiso")
    private Long idPermiso;
}
