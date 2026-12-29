package mx.gob.imss.edj.catalogos.service;

import jakarta.persistence.criteria.Predicate;
import mx.gob.imss.edj.catalogos.dto.response.PageResponseDto;
import mx.gob.imss.edj.catalogos.entity.EntidadCatalogo;
import mx.gob.imss.edj.catalogos.exception.IntentionalException;
import mx.gob.imss.edj.catalogos.repository.CatalogoRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;

/** Lectura paginada y por id de cualquier catalogo. */
public abstract class ConsultaService<E extends EntidadCatalogo, D> {

    static final int TAMANO_OMISION = 50;
    static final int TAMANO_MAXIMO = 200;

    protected final CatalogoRepository<E> repositorio;
    private final Listado listado;

    protected ConsultaService(CatalogoRepository<E> repositorio, Listado listado) {
        this.repositorio = repositorio;
        this.listado = listado;
    }

    protected abstract D aDto(E entidad);

    /**
     * Parametros: pagina (desde 0), tamano (1 a 200), activo (true por omision, false o todos), buscar
     * y los filtros propios del catalogo.
     */
    @Transactional(readOnly = true)
    public PageResponseDto<D> listar(Map<String, String> parametros) {
        int pagina = Math.max(entero(parametros, "pagina", 0), 0);
        int tamano = Math.clamp(entero(parametros, "tamano", TAMANO_OMISION), 1, TAMANO_MAXIMO);
        var solicitud = PageRequest.of(pagina, tamano, listado.orden());
        return PageResponseDto.de(repositorio.findAll(especificacion(parametros), solicitud), this::aDto);
    }

    @Transactional(readOnly = true)
    public D obtener(Long id) {
        return aDto(buscar(id));
    }

    protected E buscar(Long id) {
        return repositorio.findById(id)
                .orElseThrow(() -> IntentionalException.notFound("No existe el registro " + id + "."));
    }

    private Specification<E> especificacion(Map<String, String> parametros) {
        String activo = parametros.getOrDefault("activo", "true").toLowerCase(Locale.ROOT);
        if (!activo.equals("true") && !activo.equals("false") && !activo.equals("todos")) {
            throw IntentionalException.badRequest("El parámetro «activo» admite true, false o todos.");
        }
        String texto = parametros.getOrDefault("buscar", "").strip().toLowerCase(Locale.ROOT);
        return (raiz, consulta, cb) -> {
            var condiciones = new ArrayList<Predicate>();
            if (!activo.equals("todos")) {
                condiciones.add(cb.equal(raiz.get("indActivo"), Boolean.valueOf(activo)));
            }
            listado.filtros().forEach((parametro, atributo) -> {
                String valor = parametros.get(parametro);
                if (valor != null && !valor.isBlank()) {
                    condiciones.add(cb.equal(raiz.get(atributo),
                            convertir(parametro, valor.strip(), raiz.get(atributo).getJavaType())));
                }
            });
            if (!texto.isEmpty() && !listado.busqueda().isEmpty()) {
                String patron = "%" + texto.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_") + "%";
                condiciones.add(cb.or(listado.busqueda().stream()
                        .map(a -> cb.like(cb.lower(raiz.<String>get(a)), patron, '\\'))
                        .toArray(Predicate[]::new)));
            }
            return cb.and(condiciones.toArray(Predicate[]::new));
        };
    }

    private static Object convertir(String parametro, String valor, Class<?> tipo) {
        if (tipo == Long.class) {
            try {
                return Long.valueOf(valor);
            } catch (NumberFormatException ex) {
                throw IntentionalException.badRequest("El parámetro «" + parametro + "» debe ser numérico.");
            }
        }
        return valor;
    }

    private static int entero(Map<String, String> parametros, String nombre, int omision) {
        String valor = parametros.get(nombre);
        if (valor == null || valor.isBlank()) {
            return omision;
        }
        try {
            return Integer.parseInt(valor.strip());
        } catch (NumberFormatException ex) {
            throw IntentionalException.badRequest("El parámetro «" + nombre + "» debe ser numérico.");
        }
    }
}
