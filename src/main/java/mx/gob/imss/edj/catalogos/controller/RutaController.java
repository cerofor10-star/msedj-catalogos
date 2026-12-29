package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.response.RutaDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.RutaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/rutas")
@Tag(name = "Rutas", description = "edjc_ruta (solo lectura). Filtros: id_etapa_origen, id_modelo_version.")
public class RutaController extends ConsultaController<RutaDto> {

    public RutaController(RutaService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
