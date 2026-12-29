package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.request.OrigenDocumentoRequest;
import mx.gob.imss.edj.catalogos.dto.response.OrigenDocumentoDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.OrigenDocumentoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/origenes-documento")
@Tag(name = "Origenes de documento", description = "edjc_origen_documento.")
public class OrigenDocumentoController extends CatalogoController<OrigenDocumentoRequest, OrigenDocumentoDto> {

    public OrigenDocumentoController(OrigenDocumentoService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
