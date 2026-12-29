package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.request.DiaInhabilRequest;
import mx.gob.imss.edj.catalogos.dto.response.DiaInhabilDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.DiaInhabilService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/dias-inhabiles")
@Tag(name = "Dias inhabiles", description = "edjc_dia_inhabil. Filtros: id_calendario.")
public class DiaInhabilController extends CatalogoController<DiaInhabilRequest, DiaInhabilDto> {

    public DiaInhabilController(DiaInhabilService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
