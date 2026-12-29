package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.request.OoadRequest;
import mx.gob.imss.edj.catalogos.dto.response.OoadDto;
import mx.gob.imss.edj.catalogos.entity.Ooad;
import mx.gob.imss.edj.catalogos.repository.OoadRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class OoadService extends CatalogoService<Ooad, OoadRequest, OoadDto> {

    public OoadService(OoadRepository repositorio) {
        super(repositorio, new Listado(Map.of(), List.of("cveOoad", "nomOoad"), Sort.by("id")));
    }

    @Override
    protected OoadDto aDto(Ooad e) {
        return OoadDto.de(e);
    }

    @Override
    protected Ooad nueva() {
        return new Ooad();
    }

    @Override
    protected void aplicar(Ooad e, OoadRequest r, boolean nuevo) {
        e.setCveOoad(fijo(nuevo, "cve_ooad", e.getCveOoad(), mayusculas(r.cveOoad())));
        e.setNomOoad(limpiar(r.nomOoad()));
        if (r.indNivelCentral() != null) {
            e.setIndNivelCentral(r.indNivelCentral());
        }
    }

    @Override
    protected Integer versionActual(Ooad e) {
        return e.getNumVersionRegistro();
    }

    @Override
    protected Integer versionSolicitada(OoadRequest r) {
        return r.numVersionRegistro();
    }
}
