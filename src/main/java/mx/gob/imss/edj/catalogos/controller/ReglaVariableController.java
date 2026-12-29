package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.response.ReglaVariableDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.ReglaVariableService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/reglas-variable")
@Tag(name = "Reglas de variable", description = "edjc_regla_variable (solo lectura). Filtros: id_variable, id_modelo_version.")
public class ReglaVariableController extends ConsultaController<ReglaVariableDto> {

    public ReglaVariableController(ReglaVariableService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
