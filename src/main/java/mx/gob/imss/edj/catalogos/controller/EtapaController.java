package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.response.EtapaDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.EtapaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/etapas")
@Tag(name = "Etapas", description = "edjc_etapa (solo lectura). Filtros: id_modelo_version, id_modelo_procesal, id_rol_responsable.")
public class EtapaController extends ConsultaController<EtapaDto> {

    public EtapaController(EtapaService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
