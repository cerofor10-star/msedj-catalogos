package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

/**
 * Llave, auditoria y baja logica comunes a las tablas edjc_. Se respeta la grafia desplegada
 * (ref_usuario_* y stp_modificacion). La base exige ind_activo=false junto con stp_baja y ref_usuario_baja.
 */
@MappedSuperclass
@Getter
@Setter
public abstract class EntidadCatalogo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ind_activo")
    private Boolean indActivo = Boolean.TRUE;

    @Column(name = "stp_alta", updatable = false)
    private OffsetDateTime stpAlta;

    @Column(name = "ref_usuario_alta", length = 100, updatable = false)
    private String refUsuarioAlta;

    @Column(name = "stp_modificacion")
    private OffsetDateTime stpModificacion;

    @Column(name = "ref_usuario_modifica", length = 100)
    private String refUsuarioModifica;

    @Column(name = "stp_baja")
    private OffsetDateTime stpBaja;

    @Column(name = "ref_usuario_baja", length = 100)
    private String refUsuarioBaja;
}
