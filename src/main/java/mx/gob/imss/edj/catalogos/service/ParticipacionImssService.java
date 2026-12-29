package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.request.ParticipacionImssRequest;
import mx.gob.imss.edj.catalogos.dto.response.ParticipacionImssDto;
import mx.gob.imss.edj.catalogos.entity.ParticipacionImss;
import mx.gob.imss.edj.catalogos.repository.ParticipacionImssRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ParticipacionImssService extends CatalogoService<ParticipacionImss, ParticipacionImssRequest, ParticipacionImssDto> {

    public ParticipacionImssService(ParticipacionImssRepository repositorio) {
        super(repositorio, new Listado(Map.of(), List.of("cveParticipacion", "desParticipacion"), Sort.by("numOrden", "id")));
    }

    @Override
    protected ParticipacionImssDto aDto(ParticipacionImss e) {
        return ParticipacionImssDto.de(e);
    }

    @Override
    protected ParticipacionImss nueva() {
        return new ParticipacionImss();
    }

    @Override
    protected void aplicar(ParticipacionImss e, ParticipacionImssRequest r, boolean nuevo) {
        e.setCveParticipacion(fijo(nuevo, "cve_participacion", e.getCveParticipacion(), mayusculas(r.cveParticipacion())));
        e.setDesParticipacion(limpiar(r.desParticipacion()));
        if (r.numOrden() != null) {
            e.setNumOrden(r.numOrden());
        }
    }

    @Override
    protected Integer versionActual(ParticipacionImss e) {
        return e.getNumVersionRegistro();
    }

    @Override
    protected Integer versionSolicitada(ParticipacionImssRequest r) {
        return r.numVersionRegistro();
    }
}
