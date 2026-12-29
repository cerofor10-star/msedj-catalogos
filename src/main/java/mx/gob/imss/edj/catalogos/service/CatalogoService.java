package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.entity.EntidadCatalogo;
import mx.gob.imss.edj.catalogos.exception.IntentionalException;
import mx.gob.imss.edj.catalogos.helpers.MensajesRespuesta;
import mx.gob.imss.edj.catalogos.repository.CatalogoRepository;
import mx.gob.imss.edj.catalogos.security.ActorActual;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.OffsetDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Objects;

/** Alta, edicion, baja logica y reactivacion. Nunca se borra fisicamente. */
public abstract class CatalogoService<E extends EntidadCatalogo, R, D> extends ConsultaService<E, D> {

    @Autowired
    private Clock reloj;

    protected CatalogoService(CatalogoRepository<E> repositorio, Listado listado) {
        super(repositorio, listado);
    }

    protected abstract E nueva();

    /** Copia la solicitud a la entidad. Con nuevo=false los campos fijos no pueden cambiar. */
    protected abstract void aplicar(E entidad, R solicitud, boolean nuevo);

    /** Reglas que dependen de otras tablas; corre despues de aplicar, en alta y edicion. */
    protected void validar(E entidad, boolean nuevo) {
    }

    protected void antesDeBaja(E entidad, String motivo) {
    }

    protected void antesDeReactivar(E entidad) {
    }

    /** Version del registro para control optimista; null si la tabla no la tiene. */
    protected Integer versionActual(E entidad) {
        return null;
    }

    protected Integer versionSolicitada(R solicitud) {
        return null;
    }

    @Transactional
    public D crear(R solicitud) {
        E entidad = nueva();
        aplicar(entidad, solicitud, true);
        validar(entidad, true);
        entidad.setStpAlta(ahora());
        entidad.setRefUsuarioAlta(ActorActual.cuenta());
        return aDto(repositorio.saveAndFlush(entidad));
    }

    @Transactional
    public D actualizar(Long id, R solicitud) {
        E entidad = buscar(id);
        if (!entidad.getIndActivo()) {
            throw IntentionalException.conflict("El registro está dado de baja; reactívelo antes de editarlo.");
        }
        Integer actual = versionActual(entidad);
        if (actual != null) {
            Integer solicitada = versionSolicitada(solicitud);
            if (solicitada == null) {
                throw IntentionalException.badRequest("Falta «num_version_registro».");
            }
            if (!actual.equals(solicitada)) {
                throw IntentionalException.conflict(MensajesRespuesta.MODIFICADO_POR_OTRO);
            }
        }
        aplicar(entidad, solicitud, false);
        validar(entidad, false);
        marcarModificacion(entidad);
        return aDto(repositorio.saveAndFlush(entidad));
    }

    @Transactional
    public D darDeBaja(Long id, String motivo) {
        E entidad = buscar(id);
        if (!entidad.getIndActivo()) {
            return aDto(entidad);
        }
        antesDeBaja(entidad, motivo);
        entidad.setIndActivo(false);
        entidad.setStpBaja(ahora());
        entidad.setRefUsuarioBaja(ActorActual.cuenta());
        marcarModificacion(entidad);
        return aDto(repositorio.saveAndFlush(entidad));
    }

    @Transactional
    public D reactivar(Long id) {
        E entidad = buscar(id);
        if (entidad.getIndActivo()) {
            return aDto(entidad);
        }
        antesDeReactivar(entidad);
        entidad.setIndActivo(true);
        entidad.setStpBaja(null);
        entidad.setRefUsuarioBaja(null);
        marcarModificacion(entidad);
        return aDto(repositorio.saveAndFlush(entidad));
    }

    private void marcarModificacion(E entidad) {
        entidad.setStpModificacion(ahora());
        entidad.setRefUsuarioModifica(ActorActual.cuenta());
    }

    private OffsetDateTime ahora() {
        return OffsetDateTime.now(reloj).truncatedTo(ChronoUnit.MICROS);
    }

    // --- apoyo para aplicar() ---

    protected static String limpiar(String valor) {
        return valor == null || valor.isBlank() ? null : valor.strip();
    }

    /** Las claves se guardan en mayusculas (CHECK ck_*_cve). */
    protected static String mayusculas(String valor) {
        String limpio = limpiar(valor);
        return limpio == null ? null : limpio.toUpperCase(Locale.ROOT);
    }

    protected static <T> T fijo(boolean nuevo, String campo, T actual, T solicitado) {
        if (!nuevo && !Objects.equals(actual, solicitado)) {
            throw IntentionalException.badRequest("El campo «" + campo + "» no se puede modificar.");
        }
        return solicitado;
    }

    /** Un registro nuevo o editado solo puede apuntar a un padre que exista y este activo. */
    protected static <P extends EntidadCatalogo> P activo(CatalogoRepository<P> repositorio, Long id, String campo) {
        return repositorio.findById(id)
                .filter(EntidadCatalogo::getIndActivo)
                .orElseThrow(() -> IntentionalException.badRequest("«" + campo + "» no existe o está dado de baja."));
    }

    protected static void vigencia(java.time.LocalDate inicio, java.time.LocalDate fin) {
        if (fin != null && fin.isBefore(inicio)) {
            throw IntentionalException.badRequest("La vigencia final no puede ser anterior a la inicial.");
        }
    }
}
