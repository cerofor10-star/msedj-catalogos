package mx.gob.imss.edj.catalogos.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import mx.gob.imss.edj.catalogos.dto.response.ResponseServiceDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.helpers.MensajesRespuesta;
import mx.gob.imss.edj.catalogos.security.CodigoRol;
import mx.gob.imss.edj.catalogos.service.ConsultaService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

public abstract class ConsultaController<D> {

    private final ConsultaService<?, D> consulta;
    protected final HelpersResponseService helpers;

    protected ConsultaController(ConsultaService<?, D> consulta, HelpersResponseService helpers) {
        this.consulta = consulta;
        this.helpers = helpers;
    }

    @GetMapping
    @PreAuthorize(CodigoRol.LECTURA)
    @Operation(summary = "Listar", description = "pagina, tamano (max 200), activo (true|false|todos), buscar y filtros")
    public ResponseEntity<ResponseServiceDto> listar(@Parameter(hidden = false) @RequestParam Map<String, String> parametros) {
        return responder(helpers.buildExito(MensajesRespuesta.CONSULTA_EXITOSA, consulta.listar(parametros)));
    }

    @GetMapping("/{id}")
    @PreAuthorize(CodigoRol.LECTURA)
    @Operation(summary = "Consultar por id")
    public ResponseEntity<ResponseServiceDto> obtener(@PathVariable Long id) {
        return responder(helpers.buildExito(MensajesRespuesta.CONSULTA_EXITOSA, consulta.obtener(id)));
    }

    protected static ResponseEntity<ResponseServiceDto> responder(ResponseServiceDto respuesta) {
        return ResponseEntity.status(respuesta.code()).body(respuesta);
    }
}
