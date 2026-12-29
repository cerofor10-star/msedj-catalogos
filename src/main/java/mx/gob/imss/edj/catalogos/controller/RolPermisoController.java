package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.request.RolPermisoRequest;
import mx.gob.imss.edj.catalogos.dto.response.RolPermisoDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.RolPermisoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/roles-permisos")
@Tag(name = "Permisos por rol", description = "edjc_rol_permiso. Filtros: id_rol, id_permiso.")
public class RolPermisoController extends CatalogoController<RolPermisoRequest, RolPermisoDto> {

    public RolPermisoController(RolPermisoService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
