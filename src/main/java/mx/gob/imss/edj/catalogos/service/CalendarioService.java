package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.request.CalendarioRequest;
import mx.gob.imss.edj.catalogos.dto.response.CalendarioDto;
import mx.gob.imss.edj.catalogos.entity.Calendario;
import mx.gob.imss.edj.catalogos.repository.CalendarioRepository;
import mx.gob.imss.edj.catalogos.exception.IntentionalException;
import mx.gob.imss.edj.catalogos.repository.CatalogoItemRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CalendarioService extends CatalogoService<Calendario, CalendarioRequest, CalendarioDto> {

    private final CatalogoItemRepository items;

    public CalendarioService(CalendarioRepository repositorio, CatalogoItemRepository items) {
        super(repositorio, new Listado(Map.of(), List.of("cveCalendario", "nomCalendario"), Sort.by("id")));
        this.items = items;
    }

    @Override
    protected CalendarioDto aDto(Calendario e) {
        return CalendarioDto.de(e);
    }

    @Override
    protected Calendario nueva() {
        return new Calendario();
    }

    @Override
    protected void aplicar(Calendario e, CalendarioRequest r, boolean nuevo) {
        e.setCveCalendario(fijo(nuevo, "cve_calendario", e.getCveCalendario(), mayusculas(r.cveCalendario())));
        e.setNomCalendario(limpiar(r.nomCalendario()));
        e.setIdCatalogoItemAutoridad(r.idCatalogoItemAutoridad());
        e.setDesJurisdiccion(limpiar(r.desJurisdiccion()));
        if (r.indExcluyeFinSemana() != null) {
            e.setIndExcluyeFinSemana(r.indExcluyeFinSemana());
        }
    }

    @Override
    protected Integer versionActual(Calendario e) {
        return e.getNumVersionRegistro();
    }

    @Override
    protected Integer versionSolicitada(CalendarioRequest r) {
        return r.numVersionRegistro();
    }

    private static final String AUTORIDADES = "AUTORIDADES";

    @Override
    protected void validar(Calendario e, boolean nuevo) {
        if (e.getIdCatalogoItemAutoridad() == null) {
            e.setCveCatalogoAutoridad(null);
            return;
        }
        var item = activo(items, e.getIdCatalogoItemAutoridad(), "id_catalogo_item_autoridad");
        if (!AUTORIDADES.equals(item.getCveCatalogo())) {
            throw IntentionalException.badRequest("«id_catalogo_item_autoridad» debe ser del catálogo AUTORIDADES.");
        }
        e.setCveCatalogoAutoridad(AUTORIDADES);
    }
}
