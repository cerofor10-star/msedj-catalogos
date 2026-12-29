package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.request.CatalogoGenericoRequest;
import mx.gob.imss.edj.catalogos.dto.response.CatalogoGenericoDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.CatalogoGenericoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/genericos")
@Tag(name = "Catalogos genericos", description = "edjc_catalogo. Filtros: cve_catalogo.")
public class CatalogoGenericoController extends CatalogoController<CatalogoGenericoRequest, CatalogoGenericoDto> {

    public CatalogoGenericoController(CatalogoGenericoService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
