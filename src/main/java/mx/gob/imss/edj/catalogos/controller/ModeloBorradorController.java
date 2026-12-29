package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.response.ModeloBorradorDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.ModeloBorradorService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/modelos-borradores")
@Tag(name = "Borradores de modelo", description = "edjc_modelo_borrador (solo lectura). Filtros: id_modelo_procesal, tip_estado.")
public class ModeloBorradorController extends ConsultaController<ModeloBorradorDto> {

    public ModeloBorradorController(ModeloBorradorService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
