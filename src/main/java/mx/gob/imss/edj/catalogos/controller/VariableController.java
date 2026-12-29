package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.response.VariableDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.VariableService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/variables")
@Tag(name = "Variables", description = "edjc_variable (solo lectura). Filtros: id_etapa, id_modelo_version, tip_variable.")
public class VariableController extends ConsultaController<VariableDto> {

    public VariableController(VariableService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
