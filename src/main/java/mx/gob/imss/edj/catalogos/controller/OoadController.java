package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.request.OoadRequest;
import mx.gob.imss.edj.catalogos.dto.response.OoadDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.OoadService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/ooad")
@Tag(name = "OOAD", description = "edjc_ooad.")
public class OoadController extends CatalogoController<OoadRequest, OoadDto> {

    public OoadController(OoadService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
