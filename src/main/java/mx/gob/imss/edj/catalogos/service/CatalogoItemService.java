package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.request.CatalogoItemRequest;
import mx.gob.imss.edj.catalogos.dto.response.CatalogoItemDto;
import mx.gob.imss.edj.catalogos.entity.CatalogoItem;
import mx.gob.imss.edj.catalogos.repository.CatalogoItemRepository;
import mx.gob.imss.edj.catalogos.exception.IntentionalException;
import mx.gob.imss.edj.catalogos.entity.CatalogoCampo;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.LinkedHashMap;
import java.util.stream.Collectors;
import mx.gob.imss.edj.catalogos.repository.CatalogoCampoRepository;
import mx.gob.imss.edj.catalogos.repository.CatalogoGenericoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CatalogoItemService extends CatalogoService<CatalogoItem, CatalogoItemRequest, CatalogoItemDto> {

    private final CatalogoGenericoRepository catalogos;
    private final CatalogoCampoRepository campos;

    public CatalogoItemService(CatalogoItemRepository repositorio, CatalogoGenericoRepository catalogos, CatalogoCampoRepository campos) {
        super(repositorio, new Listado(Map.of("id_catalogo", "idCatalogo", "cve_catalogo", "cveCatalogo"), List.of("cveItem", "desItem"), Sort.by("numOrden", "id")));
        this.catalogos = catalogos;
        this.campos = campos;
    }

    @Override
    protected CatalogoItemDto aDto(CatalogoItem e) {
        return CatalogoItemDto.de(e);
    }

    @Override
    protected CatalogoItem nueva() {
        return new CatalogoItem();
    }

    @Override
    protected void aplicar(CatalogoItem e, CatalogoItemRequest r, boolean nuevo) {
        e.setIdCatalogo(fijo(nuevo, "id_catalogo", e.getIdCatalogo(), r.idCatalogo()));
        e.setCveItem(fijo(nuevo, "cve_item", e.getCveItem(), limpiar(r.cveItem())));
        e.setDesItem(limpiar(r.desItem()));
        if (r.desAtributos() != null) {
            e.setDesAtributos(r.desAtributos());
        }
        if (r.numOrden() != null) {
            e.setNumOrden(r.numOrden());
        }
    }

    @Override
    protected Integer versionActual(CatalogoItem e) {
        return e.getNumVersionRegistro();
    }

    @Override
    protected Integer versionSolicitada(CatalogoItemRequest r) {
        return r.numVersionRegistro();
    }

    /** cve_catalogo se copia del catalogo padre; des_atributos se valida contra edjc_catalogo_campo. */
    @Override
    protected void validar(CatalogoItem e, boolean nuevo) {
        e.setCveCatalogo(activo(catalogos, e.getIdCatalogo(), "id_catalogo").getCveCatalogo());
        if (e.getDesAtributos() == null) {
            e.setDesAtributos(new LinkedHashMap<>());
        }
        Map<String, CatalogoCampo> declarados = campos.findByIdCatalogoAndIndActivoTrue(e.getIdCatalogo()).stream()
                .filter(c -> !c.getIndCampoBase())
                .collect(Collectors.toMap(CatalogoCampo::getNomCampo, c -> c));
        for (String nombre : e.getDesAtributos().keySet()) {
            if (!declarados.containsKey(nombre)) {
                throw IntentionalException.badRequest("El atributo «" + nombre + "» no está declarado en el catálogo.");
            }
        }
        declarados.forEach((nombre, campo) -> {
            Object valor = e.getDesAtributos().get(nombre);
            if (valor == null || valor.toString().isBlank()) {
                if (campo.getIndObligatorio()) {
                    throw IntentionalException.badRequest("El atributo «" + nombre + "» es obligatorio.");
                }
            } else if (!esDeTipo(valor, campo.getTipDato())) {
                throw IntentionalException.badRequest("El atributo «" + nombre + "» debe ser " + campo.getTipDato() + ".");
            }
        });
    }

    private static boolean esDeTipo(Object valor, String tipo) {
        return switch (tipo) {
            case "NUMERO" -> valor instanceof Number;
            case "BOOLEANO" -> valor instanceof Boolean;
            case "FECHA" -> {
                try {
                    LocalDate.parse(valor.toString());
                    yield true;
                } catch (DateTimeParseException ex) {
                    yield false;
                }
            }
            default -> valor instanceof String;
        };
    }
}
