package mx.gob.imss.edj.catalogos.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import mx.gob.imss.edj.catalogos.dto.response.ResponseServiceDto;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.helpers.MensajesRespuesta;
import mx.gob.imss.edj.catalogos.security.CodigoRol;
import mx.gob.imss.edj.catalogos.service.CatalogoService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

public abstract class CatalogoController<R, D> extends ConsultaController<D> {

    private final CatalogoService<?, R, D> servicio;

    protected CatalogoController(CatalogoService<?, R, D> servicio, HelpersResponseService helpers) {
        super(servicio, helpers);
        this.servicio = servicio;
    }

    @PostMapping
    @PreAuthorize(CodigoRol.ADMINISTRAR)
    @Operation(summary = "Crear")
    public ResponseEntity<ResponseServiceDto> crear(@Valid @RequestBody R solicitud) {
        return responder(helpers.buildCreado(MensajesRespuesta.REGISTRO_CREADO, servicio.crear(solicitud)));
    }

    @PutMapping("/{id}")
    @PreAuthorize(CodigoRol.ADMINISTRAR)
    @Operation(summary = "Actualizar")
    public ResponseEntity<ResponseServiceDto> actualizar(@PathVariable Long id, @Valid @RequestBody R solicitud) {
        return responder(helpers.buildExito(MensajesRespuesta.REGISTRO_ACTUALIZADO, servicio.actualizar(id, solicitud)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(CodigoRol.ADMINISTRAR)
    @Operation(summary = "Baja logica", description = "«motivo» solo es obligatorio en modelos procesales")
    public ResponseEntity<ResponseServiceDto> baja(@PathVariable Long id,
                                                   @RequestParam(required = false) String motivo) {
        return responder(helpers.buildExito(MensajesRespuesta.REGISTRO_BAJA, servicio.darDeBaja(id, motivo)));
    }

    @PatchMapping("/{id}/reactivar")
    @PreAuthorize(CodigoRol.ADMINISTRAR)
    @Operation(summary = "Reactivar")
    public ResponseEntity<ResponseServiceDto> reactivar(@PathVariable Long id) {
        return responder(helpers.buildExito(MensajesRespuesta.REGISTRO_REACTIVADO, servicio.reactivar(id)));
    }
}
