package mx.gob.imss.edj.catalogos.security;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

/** Cuenta (dominio\\cuenta) del token; se guarda en las columnas ref_usuario_*. */
public final class ActorActual {

    private static final int LONGITUD = 100;

    private ActorActual() {
    }

    public static String cuenta() {
        var autenticacion = SecurityContextHolder.getContext().getAuthentication();
        if (autenticacion instanceof JwtAuthenticationToken jwt) {
            String cuenta = jwt.getToken().getClaimAsString("cuenta");
            if (cuenta != null && !cuenta.isBlank()) {
                return cuenta.length() > LONGITUD ? cuenta.substring(0, LONGITUD) : cuenta;
            }
        }
        return "msedj-catalogos";
    }
}
