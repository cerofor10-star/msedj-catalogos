package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.request.ModalidadAgendaRequest;
import mx.gob.imss.edj.catalogos.dto.response.ModalidadAgendaDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.ModalidadAgendaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/modalidades-agenda")
@Tag(name = "Modalidades de agenda", description = "edjc_modalidad_agenda.")
public class ModalidadAgendaController extends CatalogoController<ModalidadAgendaRequest, ModalidadAgendaDto> {

    public ModalidadAgendaController(ModalidadAgendaService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
