package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.response.ConfigPlazoDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.ConfigPlazoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/config-plazos")
@Tag(name = "Configuracion de plazos", description = "edjc_config_plazo (solo lectura). Filtros: id_variable, id_modelo_version.")
public class ConfigPlazoController extends ConsultaController<ConfigPlazoDto> {

    public ConfigPlazoController(ConfigPlazoService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
