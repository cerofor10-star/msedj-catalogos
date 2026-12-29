package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.request.EstadoAgendaRequest;
import mx.gob.imss.edj.catalogos.dto.response.EstadoAgendaDto;
import mx.gob.imss.edj.catalogos.entity.EstadoAgenda;
import mx.gob.imss.edj.catalogos.repository.EstadoAgendaRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class EstadoAgendaService extends CatalogoService<EstadoAgenda, EstadoAgendaRequest, EstadoAgendaDto> {

    public EstadoAgendaService(EstadoAgendaRepository repositorio) {
        super(repositorio, new Listado(Map.of(), List.of("cveEstadoAgenda", "desEstadoAgenda"), Sort.by("numOrden", "id")));
    }

    @Override
    protected EstadoAgendaDto aDto(EstadoAgenda e) {
        return EstadoAgendaDto.de(e);
    }

    @Override
    protected EstadoAgenda nueva() {
        return new EstadoAgenda();
    }

    @Override
    protected void aplicar(EstadoAgenda e, EstadoAgendaRequest r, boolean nuevo) {
        e.setCveEstadoAgenda(fijo(nuevo, "cve_estado_agenda", e.getCveEstadoAgenda(), mayusculas(r.cveEstadoAgenda())));
        e.setDesEstadoAgenda(limpiar(r.desEstadoAgenda()));
        if (r.indEstadoFinal() != null) {
            e.setIndEstadoFinal(r.indEstadoFinal());
        }
        if (r.numOrden() != null) {
            e.setNumOrden(r.numOrden());
        }
    }

    @Override
    protected Integer versionActual(EstadoAgenda e) {
        return e.getNumVersionRegistro();
    }

    @Override
    protected Integer versionSolicitada(EstadoAgendaRequest r) {
        return r.numVersionRegistro();
    }
}
