package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.request.CatalogoGenericoRequest;
import mx.gob.imss.edj.catalogos.dto.response.CatalogoGenericoDto;
import mx.gob.imss.edj.catalogos.entity.CatalogoGenerico;
import mx.gob.imss.edj.catalogos.repository.CatalogoGenericoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CatalogoGenericoService extends CatalogoService<CatalogoGenerico, CatalogoGenericoRequest, CatalogoGenericoDto> {

    public CatalogoGenericoService(CatalogoGenericoRepository repositorio) {
        super(repositorio, new Listado(Map.of("cve_catalogo", "cveCatalogo"), List.of("cveCatalogo", "nomCatalogo"), Sort.by("id")));
    }

    @Override
    protected CatalogoGenericoDto aDto(CatalogoGenerico e) {
        return CatalogoGenericoDto.de(e);
    }

    @Override
    protected CatalogoGenerico nueva() {
        return new CatalogoGenerico();
    }

    @Override
    protected void aplicar(CatalogoGenerico e, CatalogoGenericoRequest r, boolean nuevo) {
        e.setCveCatalogo(fijo(nuevo, "cve_catalogo", e.getCveCatalogo(), mayusculas(r.cveCatalogo())));
        e.setNomCatalogo(limpiar(r.nomCatalogo()));
        e.setDesCatalogo(limpiar(r.desCatalogo()));
    }

    @Override
    protected Integer versionActual(CatalogoGenerico e) {
        return e.getNumVersionRegistro();
    }

    @Override
    protected Integer versionSolicitada(CatalogoGenericoRequest r) {
        return r.numVersionRegistro();
    }
}
