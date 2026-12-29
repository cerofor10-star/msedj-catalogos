package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.request.PrioridadAgendaRequest;
import mx.gob.imss.edj.catalogos.dto.response.PrioridadAgendaDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.PrioridadAgendaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/prioridades-agenda")
@Tag(name = "Prioridades de agenda", description = "edjc_prioridad_agenda.")
public class PrioridadAgendaController extends CatalogoController<PrioridadAgendaRequest, PrioridadAgendaDto> {

    public PrioridadAgendaController(PrioridadAgendaService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
