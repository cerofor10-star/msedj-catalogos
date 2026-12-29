package mx.gob.imss.edj.catalogos.security;

/** Roles de edjc_rol. Solo ADMIN tiene el permiso ADMINISTRAR en edjc_rol_permiso. */
public final class CodigoRol {

    public static final String ADMIN = "ADMIN";
    public static final String LECTURA = "hasAnyRole('OPERATIVO','SUPERVISOR','CENTRAL','ADMIN')";
    public static final String ADMINISTRAR = "hasRole('ADMIN')";

    private CodigoRol() {
    }
}
