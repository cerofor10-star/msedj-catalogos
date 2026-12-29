package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.request.EstadoAgendaRequest;
import mx.gob.imss.edj.catalogos.dto.response.EstadoAgendaDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.EstadoAgendaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/estados-agenda")
@Tag(name = "Estados de agenda", description = "edjc_estado_agenda.")
public class EstadoAgendaController extends CatalogoController<EstadoAgendaRequest, EstadoAgendaDto> {

    public EstadoAgendaController(EstadoAgendaService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
