package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.request.PermisoRequest;
import mx.gob.imss.edj.catalogos.dto.response.PermisoDto;
import mx.gob.imss.edj.catalogos.entity.Permiso;
import mx.gob.imss.edj.catalogos.repository.PermisoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class PermisoService extends CatalogoService<Permiso, PermisoRequest, PermisoDto> {

    public PermisoService(PermisoRepository repositorio) {
        super(repositorio, new Listado(Map.of(), List.of("cvePermiso", "desPermiso"), Sort.by("numOrden", "id")));
    }

    @Override
    protected PermisoDto aDto(Permiso e) {
        return PermisoDto.de(e);
    }

    @Override
    protected Permiso nueva() {
        return new Permiso();
    }

    @Override
    protected void aplicar(Permiso e, PermisoRequest r, boolean nuevo) {
        e.setCvePermiso(fijo(nuevo, "cve_permiso", e.getCvePermiso(), mayusculas(r.cvePermiso())));
        e.setDesPermiso(limpiar(r.desPermiso()));
        if (r.numOrden() != null) {
            e.setNumOrden(r.numOrden());
        }
    }
}
