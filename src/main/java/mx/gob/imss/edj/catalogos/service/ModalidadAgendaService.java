package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.request.ModalidadAgendaRequest;
import mx.gob.imss.edj.catalogos.dto.response.ModalidadAgendaDto;
import mx.gob.imss.edj.catalogos.entity.ModalidadAgenda;
import mx.gob.imss.edj.catalogos.repository.ModalidadAgendaRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ModalidadAgendaService extends CatalogoService<ModalidadAgenda, ModalidadAgendaRequest, ModalidadAgendaDto> {

    public ModalidadAgendaService(ModalidadAgendaRepository repositorio) {
        super(repositorio, new Listado(Map.of(), List.of("cveModalidad", "desModalidad"), Sort.by("numOrden", "id")));
    }

    @Override
    protected ModalidadAgendaDto aDto(ModalidadAgenda e) {
        return ModalidadAgendaDto.de(e);
    }

    @Override
    protected ModalidadAgenda nueva() {
        return new ModalidadAgenda();
    }

    @Override
    protected void aplicar(ModalidadAgenda e, ModalidadAgendaRequest r, boolean nuevo) {
        e.setCveModalidad(fijo(nuevo, "cve_modalidad", e.getCveModalidad(), mayusculas(r.cveModalidad())));
        e.setDesModalidad(limpiar(r.desModalidad()));
        if (r.numOrden() != null) {
            e.setNumOrden(r.numOrden());
        }
    }

    @Override
    protected Integer versionActual(ModalidadAgenda e) {
        return e.getNumVersionRegistro();
    }

    @Override
    protected Integer versionSolicitada(ModalidadAgendaRequest r) {
        return r.numVersionRegistro();
    }
}
