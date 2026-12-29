package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.request.PermisoRequest;
import mx.gob.imss.edj.catalogos.dto.response.PermisoDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.PermisoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/permisos")
@Tag(name = "Permisos", description = "edjc_permiso.")
public class PermisoController extends CatalogoController<PermisoRequest, PermisoDto> {

    public PermisoController(PermisoService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
