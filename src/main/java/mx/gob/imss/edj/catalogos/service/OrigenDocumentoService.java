package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.request.OrigenDocumentoRequest;
import mx.gob.imss.edj.catalogos.dto.response.OrigenDocumentoDto;
import mx.gob.imss.edj.catalogos.entity.OrigenDocumento;
import mx.gob.imss.edj.catalogos.repository.OrigenDocumentoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class OrigenDocumentoService extends CatalogoService<OrigenDocumento, OrigenDocumentoRequest, OrigenDocumentoDto> {

    public OrigenDocumentoService(OrigenDocumentoRepository repositorio) {
        super(repositorio, new Listado(Map.of(), List.of("cveOrigenDocumento", "desOrigenDocumento"), Sort.by("numOrden", "id")));
    }

    @Override
    protected OrigenDocumentoDto aDto(OrigenDocumento e) {
        return OrigenDocumentoDto.de(e);
    }

    @Override
    protected OrigenDocumento nueva() {
        return new OrigenDocumento();
    }

    @Override
    protected void aplicar(OrigenDocumento e, OrigenDocumentoRequest r, boolean nuevo) {
        e.setCveOrigenDocumento(fijo(nuevo, "cve_origen_documento", e.getCveOrigenDocumento(), mayusculas(r.cveOrigenDocumento())));
        e.setDesOrigenDocumento(limpiar(r.desOrigenDocumento()));
        if (r.numOrden() != null) {
            e.setNumOrden(r.numOrden());
        }
    }

    @Override
    protected Integer versionActual(OrigenDocumento e) {
        return e.getNumVersionRegistro();
    }

    @Override
    protected Integer versionSolicitada(OrigenDocumentoRequest r) {
        return r.numVersionRegistro();
    }
}
