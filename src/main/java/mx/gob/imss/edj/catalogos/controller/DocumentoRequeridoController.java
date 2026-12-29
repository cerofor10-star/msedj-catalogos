package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.dto.response.DocumentoRequeridoDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.DocumentoRequeridoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/catalogos/documentos-requeridos")
@Tag(name = "Documentos requeridos", description = "edjc_documento_requerido (solo lectura). Filtros: id_etapa.")
public class DocumentoRequeridoController extends ConsultaController<DocumentoRequeridoDto> {

    public DocumentoRequeridoController(DocumentoRequeridoService servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
    }
}
