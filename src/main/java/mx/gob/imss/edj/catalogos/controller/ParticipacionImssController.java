package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.request.ParticipacionImssRequest;
import mx.gob.imss.edj.catalogos.dto.response.ParticipacionImssDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.ParticipacionImssService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/participaciones-imss")
@Tag(name = "Participacion del IMSS", description = "edjc_participacion_imss.")
public class ParticipacionImssController extends CatalogoController<ParticipacionImssRequest, ParticipacionImssDto> {

    public ParticipacionImssController(ParticipacionImssService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
