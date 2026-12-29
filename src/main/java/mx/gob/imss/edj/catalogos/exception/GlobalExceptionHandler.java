package mx.gob.imss.edj.catalogos.exception;

import mx.gob.imss.edj.catalogos.dto.response.ResponseServiceDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.helpers.MensajesRespuesta;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.sql.SQLException;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    private static final Logger LOG = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    private static final String DUPLICADO_SQL = "23505";

    private final HelpersResponseService helpers;

    public GlobalExceptionHandler(HelpersResponseService helpers) {
        this.helpers = helpers;
    }

    @ExceptionHandler(IntentionalException.class)
    public ResponseEntity<ResponseServiceDto> negocio(IntentionalException ex) {
        return responder(ex.getEstado(), ex.getMessage());
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ResponseServiceDto> accesoDenegado(AccessDeniedException ex) {
        return responder(HttpStatus.FORBIDDEN, MensajesRespuesta.NO_AUTORIZADO);
    }

    @ExceptionHandler(OptimisticLockingFailureException.class)
    public ResponseEntity<ResponseServiceDto> concurrencia(OptimisticLockingFailureException ex) {
        return responder(HttpStatus.CONFLICT, MensajesRespuesta.MODIFICADO_POR_OTRO);
    }

    /** Restricciones de la base (UNIQUE, FK, CHECK). El detalle de PostgreSQL no se publica. */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ResponseServiceDto> integridad(DataIntegrityViolationException ex) {
        boolean duplicado = ex.getMostSpecificCause() instanceof SQLException sql && DUPLICADO_SQL.equals(sql.getSQLState());
        LOG.warn("Restriccion de base de datos: {}", ex.getMostSpecificCause().getClass().getSimpleName());
        return responder(HttpStatus.CONFLICT, duplicado ? MensajesRespuesta.DUPLICADO : MensajesRespuesta.CONFLICTO);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseServiceDto> inesperado(Exception ex) {
        LOG.error("Error no controlado", ex);
        return responder(HttpStatus.INTERNAL_SERVER_ERROR, MensajesRespuesta.ERROR_INTERNO);
    }

    @Override
    protected ResponseEntity<Object> handleExceptionInternal(Exception ex, Object body, HttpHeaders headers,
                                                             HttpStatusCode estado, WebRequest request) {
        HttpStatus http = HttpStatus.valueOf(estado.value());
        String mensaje = http.is5xxServerError() ? MensajesRespuesta.ERROR_INTERNO : MensajesRespuesta.SOLICITUD_INVALIDA;
        return ResponseEntity.status(http).headers(headers).body(helpers.buildError(mensaje, http));
    }

    private ResponseEntity<ResponseServiceDto> responder(HttpStatus estado, String mensaje) {
        return ResponseEntity.status(estado).body(helpers.buildError(mensaje, estado));
    }
}
