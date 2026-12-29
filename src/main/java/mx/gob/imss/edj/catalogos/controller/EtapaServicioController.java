package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.response.EtapaServicioDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.EtapaServicioService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/etapas-servicios")
@Tag(name = "Servicios por etapa", description = "edjc_etapa_servicio (solo lectura). Filtros: id_etapa.")
public class EtapaServicioController extends ConsultaController<EtapaServicioDto> {

    public EtapaServicioController(EtapaServicioService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
