package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.request.PrioridadAgendaRequest;
import mx.gob.imss.edj.catalogos.dto.response.PrioridadAgendaDto;
import mx.gob.imss.edj.catalogos.entity.PrioridadAgenda;
import mx.gob.imss.edj.catalogos.repository.PrioridadAgendaRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class PrioridadAgendaService extends CatalogoService<PrioridadAgenda, PrioridadAgendaRequest, PrioridadAgendaDto> {

    public PrioridadAgendaService(PrioridadAgendaRepository repositorio) {
        super(repositorio, new Listado(Map.of(), List.of("cvePrioridad", "desPrioridad"), Sort.by("numOrden", "id")));
    }

    @Override
    protected PrioridadAgendaDto aDto(PrioridadAgenda e) {
        return PrioridadAgendaDto.de(e);
    }

    @Override
    protected PrioridadAgenda nueva() {
        return new PrioridadAgenda();
    }

    @Override
    protected void aplicar(PrioridadAgenda e, PrioridadAgendaRequest r, boolean nuevo) {
        e.setCvePrioridad(fijo(nuevo, "cve_prioridad", e.getCvePrioridad(), mayusculas(r.cvePrioridad())));
        e.setDesPrioridad(limpiar(r.desPrioridad()));
        if (r.numOrden() != null) {
            e.setNumOrden(r.numOrden());
        }
    }

    @Override
    protected Integer versionActual(PrioridadAgenda e) {
        return e.getNumVersionRegistro();
    }

    @Override
    protected Integer versionSolicitada(PrioridadAgendaRequest r) {
        return r.numVersionRegistro();
    }
}
