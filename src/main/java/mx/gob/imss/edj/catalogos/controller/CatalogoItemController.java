package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.request.CatalogoItemRequest;
import mx.gob.imss.edj.catalogos.dto.response.CatalogoItemDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.CatalogoItemService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/genericos-items")
@Tag(name = "Items de catalogo generico", description = "edjc_catalogo_item. Filtros: id_catalogo, cve_catalogo.")
public class CatalogoItemController extends CatalogoController<CatalogoItemRequest, CatalogoItemDto> {

    public CatalogoItemController(CatalogoItemService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
