package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.request.ServicioInstitucionalRequest;
import mx.gob.imss.edj.catalogos.dto.response.ServicioInstitucionalDto;
import mx.gob.imss.edj.catalogos.entity.ServicioInstitucional;
import mx.gob.imss.edj.catalogos.repository.ServicioInstitucionalRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ServicioInstitucionalService extends CatalogoService<ServicioInstitucional, ServicioInstitucionalRequest, ServicioInstitucionalDto> {

    public ServicioInstitucionalService(ServicioInstitucionalRepository repositorio) {
        super(repositorio, new Listado(Map.of(), List.of("cveServicio", "desServicio"), Sort.by("numOrden", "id")));
    }

    @Override
    protected ServicioInstitucionalDto aDto(ServicioInstitucional e) {
        return ServicioInstitucionalDto.de(e);
    }

    @Override
    protected ServicioInstitucional nueva() {
        return new ServicioInstitucional();
    }

    @Override
    protected void aplicar(ServicioInstitucional e, ServicioInstitucionalRequest r, boolean nuevo) {
        e.setCveServicio(fijo(nuevo, "cve_servicio", e.getCveServicio(), mayusculas(r.cveServicio())));
        e.setDesServicio(limpiar(r.desServicio()));
        if (r.numOrden() != null) {
            e.setNumOrden(r.numOrden());
        }
    }

    @Override
    protected Integer versionActual(ServicioInstitucional e) {
        return e.getNumVersionRegistro();
    }

    @Override
    protected Integer versionSolicitada(ServicioInstitucionalRequest r) {
        return r.numVersionRegistro();
    }
}
