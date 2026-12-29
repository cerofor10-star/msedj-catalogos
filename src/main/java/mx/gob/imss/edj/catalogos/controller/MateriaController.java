package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.request.MateriaRequest;
import mx.gob.imss.edj.catalogos.dto.response.MateriaDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.MateriaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/materias")
@Tag(name = "Materias juridicas", description = "edjc_materia.")
public class MateriaController extends CatalogoController<MateriaRequest, MateriaDto> {

    public MateriaController(MateriaService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
