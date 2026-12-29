package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.request.CatalogoCampoRequest;
import mx.gob.imss.edj.catalogos.dto.response.CatalogoCampoDto;
import mx.gob.imss.edj.catalogos.entity.CatalogoCampo;
import mx.gob.imss.edj.catalogos.repository.CatalogoCampoRepository;
import mx.gob.imss.edj.catalogos.exception.IntentionalException;
import mx.gob.imss.edj.catalogos.repository.CatalogoGenericoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CatalogoCampoService extends CatalogoService<CatalogoCampo, CatalogoCampoRequest, CatalogoCampoDto> {

    private final CatalogoGenericoRepository catalogos;

    public CatalogoCampoService(CatalogoCampoRepository repositorio, CatalogoGenericoRepository catalogos) {
        super(repositorio, new Listado(Map.of("id_catalogo", "idCatalogo"), List.of("nomCampo"), Sort.by("numOrden", "id")));
        this.catalogos = catalogos;
    }

    @Override
    protected CatalogoCampoDto aDto(CatalogoCampo e) {
        return CatalogoCampoDto.de(e);
    }

    @Override
    protected CatalogoCampo nueva() {
        return new CatalogoCampo();
    }

    @Override
    protected void aplicar(CatalogoCampo e, CatalogoCampoRequest r, boolean nuevo) {
        e.setIdCatalogo(fijo(nuevo, "id_catalogo", e.getIdCatalogo(), r.idCatalogo()));
        e.setNomCampo(fijo(nuevo, "nom_campo", e.getNomCampo(), limpiar(r.nomCampo())));
        e.setTipDato(limpiar(r.tipDato()));
        if (r.indCampoBase() != null) {
            e.setIndCampoBase(r.indCampoBase());
        }
        if (r.indObligatorio() != null) {
            e.setIndObligatorio(r.indObligatorio());
        }
        if (r.indClaveDefecto() != null) {
            e.setIndClaveDefecto(r.indClaveDefecto());
        }
        if (r.indVisibleDefecto() != null) {
            e.setIndVisibleDefecto(r.indVisibleDefecto());
        }
        if (r.numOrden() != null) {
            e.setNumOrden(r.numOrden());
        }
    }

    @Override
    protected Integer versionActual(CatalogoCampo e) {
        return e.getNumVersionRegistro();
    }

    @Override
    protected Integer versionSolicitada(CatalogoCampoRequest r) {
        return r.numVersionRegistro();
    }

    @Override
    protected void validar(CatalogoCampo e, boolean nuevo) {
        activo(catalogos, e.getIdCatalogo(), "id_catalogo");
        if (!TIPOS.contains(e.getTipDato())) {
            throw IntentionalException.badRequest("«tip_dato» admite TEXTO, NUMERO, FECHA o BOOLEANO.");
        }
    }

    @Override
    protected void antesDeBaja(CatalogoCampo e, String motivo) {
        if (e.getIndCampoBase()) {
            throw IntentionalException.conflict("Los campos base de un catálogo no se pueden dar de baja.");
        }
    }

    private static final List<String> TIPOS = List.of("TEXTO", "NUMERO", "FECHA", "BOOLEANO");
}
