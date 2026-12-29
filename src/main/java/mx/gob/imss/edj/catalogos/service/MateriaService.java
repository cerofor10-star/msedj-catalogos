package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.request.MateriaRequest;
import mx.gob.imss.edj.catalogos.dto.response.MateriaDto;
import mx.gob.imss.edj.catalogos.entity.Materia;
import mx.gob.imss.edj.catalogos.repository.MateriaRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class MateriaService extends CatalogoService<Materia, MateriaRequest, MateriaDto> {

    public MateriaService(MateriaRepository repositorio) {
        super(repositorio, new Listado(Map.of(), List.of("cveMateria", "desMateria"), Sort.by("numOrden", "id")));
    }

    @Override
    protected MateriaDto aDto(Materia e) {
        return MateriaDto.de(e);
    }

    @Override
    protected Materia nueva() {
        return new Materia();
    }

    @Override
    protected void aplicar(Materia e, MateriaRequest r, boolean nuevo) {
        e.setCveMateria(fijo(nuevo, "cve_materia", e.getCveMateria(), mayusculas(r.cveMateria())));
        e.setDesMateria(limpiar(r.desMateria()));
        if (r.numOrden() != null) {
            e.setNumOrden(r.numOrden());
        }
    }

    @Override
    protected Integer versionActual(Materia e) {
        return e.getNumVersionRegistro();
    }

    @Override
    protected Integer versionSolicitada(MateriaRequest r) {
        return r.numVersionRegistro();
    }
}
