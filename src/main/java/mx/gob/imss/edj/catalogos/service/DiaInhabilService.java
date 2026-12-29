package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.request.DiaInhabilRequest;
import mx.gob.imss.edj.catalogos.dto.response.DiaInhabilDto;
import mx.gob.imss.edj.catalogos.entity.DiaInhabil;
import mx.gob.imss.edj.catalogos.repository.DiaInhabilRepository;
import mx.gob.imss.edj.catalogos.repository.CalendarioRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class DiaInhabilService extends CatalogoService<DiaInhabil, DiaInhabilRequest, DiaInhabilDto> {

    private final CalendarioRepository calendarios;

    public DiaInhabilService(DiaInhabilRepository repositorio, CalendarioRepository calendarios) {
        super(repositorio, new Listado(Map.of("id_calendario", "idCalendario"), List.of("desMotivo"), Sort.by("fecInhabil", "id")));
        this.calendarios = calendarios;
    }

    @Override
    protected DiaInhabilDto aDto(DiaInhabil e) {
        return DiaInhabilDto.de(e);
    }

    @Override
    protected DiaInhabil nueva() {
        return new DiaInhabil();
    }

    @Override
    protected void aplicar(DiaInhabil e, DiaInhabilRequest r, boolean nuevo) {
        e.setIdCalendario(fijo(nuevo, "id_calendario", e.getIdCalendario(), r.idCalendario()));
        e.setFecInhabil(fijo(nuevo, "fec_inhabil", e.getFecInhabil(), r.fecInhabil()));
        e.setDesMotivo(limpiar(r.desMotivo()));
    }

    @Override
    protected Integer versionActual(DiaInhabil e) {
        return e.getNumVersionRegistro();
    }

    @Override
    protected Integer versionSolicitada(DiaInhabilRequest r) {
        return r.numVersionRegistro();
    }

    @Override
    protected void validar(DiaInhabil e, boolean nuevo) {
        activo(calendarios, e.getIdCalendario(), "id_calendario");
    }
}
