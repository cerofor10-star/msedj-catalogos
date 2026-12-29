package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.request.ServicioInstitucionalRequest;
import mx.gob.imss.edj.catalogos.dto.response.ServicioInstitucionalDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.ServicioInstitucionalService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/servicios-institucionales")
@Tag(name = "Servicios institucionales", description = "edjc_servicio_institucional.")
public class ServicioInstitucionalController extends CatalogoController<ServicioInstitucionalRequest, ServicioInstitucionalDto> {

    public ServicioInstitucionalController(ServicioInstitucionalService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
