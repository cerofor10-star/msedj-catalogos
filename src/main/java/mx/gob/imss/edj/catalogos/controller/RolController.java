package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.request.RolRequest;
import mx.gob.imss.edj.catalogos.dto.response.RolDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.RolService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/roles")
@Tag(name = "Roles", description = "edjc_rol.")
public class RolController extends CatalogoController<RolRequest, RolDto> {

    public RolController(RolService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
