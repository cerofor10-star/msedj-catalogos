package mx.gob.imss.edj.catalogos.exception;

import org.springframework.http.HttpStatus;

/** Error de negocio. El mensaje es publico: no debe llevar datos personales ni texto tecnico. */
public class IntentionalException extends RuntimeException {

    private final HttpStatus estado;

    private IntentionalException(HttpStatus estado, String mensaje) {
        super(mensaje);
        this.estado = estado;
    }

    public static IntentionalException badRequest(String mensaje) {
        return new IntentionalException(HttpStatus.BAD_REQUEST, mensaje);
    }

    public static IntentionalException notFound(String mensaje) {
        return new IntentionalException(HttpStatus.NOT_FOUND, mensaje);
    }

    public static IntentionalException conflict(String mensaje) {
        return new IntentionalException(HttpStatus.CONFLICT, mensaje);
    }

    public HttpStatus getEstado() {
        return estado;
    }
}
