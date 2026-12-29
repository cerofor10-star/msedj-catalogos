package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.request.CalendarioRequest;
import mx.gob.imss.edj.catalogos.dto.response.CalendarioDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.CalendarioService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/calendarios")
@Tag(name = "Calendarios", description = "edjc_calendario.")
public class CalendarioController extends CatalogoController<CalendarioRequest, CalendarioDto> {

    public CalendarioController(CalendarioService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
