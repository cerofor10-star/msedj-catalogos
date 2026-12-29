package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.response.VariableDto;
import mx.gob.imss.edj.catalogos.entity.Variable;
import mx.gob.imss.edj.catalogos.repository.VariableRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/** Solo lectura. */
@Service
public class VariableService extends ConsultaService<Variable, VariableDto> {

    public VariableService(VariableRepository repositorio) {
        super(repositorio, new Listado(Map.of("id_etapa", "idEtapa", "id_modelo_version", "idModeloVersion", "tip_variable", "tipVariable"), List.of("nomVariable"), Sort.by("numOrden", "id")));
    }

    @Override
    protected VariableDto aDto(Variable e) {
        return VariableDto.de(e);
    }
}
