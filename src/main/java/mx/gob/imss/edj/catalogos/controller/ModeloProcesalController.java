package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.request.ModeloProcesalRequest;
import mx.gob.imss.edj.catalogos.dto.response.ModeloProcesalDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.ModeloProcesalService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/modelos-procesales")
@Tag(name = "Modelos procesales", description = "edjc_modelo_procesal. Filtros: id_materia, id_participacion_imss.")
public class ModeloProcesalController extends CatalogoController<ModeloProcesalRequest, ModeloProcesalDto> {

    public ModeloProcesalController(ModeloProcesalService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
