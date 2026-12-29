package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.response.ModeloVersionDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.ModeloVersionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/modelos-versiones")
@Tag(name = "Versiones de modelo", description = "edjc_modelo_version (solo lectura). Filtros: id_modelo_procesal, tip_estado.")
public class ModeloVersionController extends ConsultaController<ModeloVersionDto> {

    public ModeloVersionController(ModeloVersionService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
