package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.request.RolPermisoRequest;
import mx.gob.imss.edj.catalogos.dto.response.RolPermisoDto;
import mx.gob.imss.edj.catalogos.entity.RolPermiso;
import mx.gob.imss.edj.catalogos.repository.RolPermisoRepository;
import mx.gob.imss.edj.catalogos.repository.RolRepository;
import mx.gob.imss.edj.catalogos.repository.PermisoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class RolPermisoService extends CatalogoService<RolPermiso, RolPermisoRequest, RolPermisoDto> {

    private final RolRepository roles;
    private final PermisoRepository permisos;

    public RolPermisoService(RolPermisoRepository repositorio, RolRepository roles, PermisoRepository permisos) {
        super(repositorio, new Listado(Map.of("id_rol", "idRol", "id_permiso", "idPermiso"), List.of(), Sort.by("id")));
        this.roles = roles;
        this.permisos = permisos;
    }

    @Override
    protected RolPermisoDto aDto(RolPermiso e) {
        return RolPermisoDto.de(e);
    }

    @Override
    protected RolPermiso nueva() {
        return new RolPermiso();
    }

    @Override
    protected void aplicar(RolPermiso e, RolPermisoRequest r, boolean nuevo) {
        e.setIdRol(fijo(nuevo, "id_rol", e.getIdRol(), r.idRol()));
        e.setIdPermiso(fijo(nuevo, "id_permiso", e.getIdPermiso(), r.idPermiso()));
    }

    @Override
    protected void validar(RolPermiso e, boolean nuevo) {
        activo(roles, e.getIdRol(), "id_rol");
        activo(permisos, e.getIdPermiso(), "id_permiso");
    }

    @Override
    protected void antesDeReactivar(RolPermiso e) {
        validar(e, false);
    }
}
