package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.request.CatalogoCampoRequest;
import mx.gob.imss.edj.catalogos.dto.response.CatalogoCampoDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.CatalogoCampoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/genericos-campos")
@Tag(name = "Campos de catalogo generico", description = "edjc_catalogo_campo. Filtros: id_catalogo.")
public class CatalogoCampoController extends CatalogoController<CatalogoCampoRequest, CatalogoCampoDto> {

    public CatalogoCampoController(CatalogoCampoService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
