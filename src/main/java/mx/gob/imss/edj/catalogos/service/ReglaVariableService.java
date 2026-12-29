package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.response.ReglaVariableDto;
import mx.gob.imss.edj.catalogos.entity.ReglaVariable;
import mx.gob.imss.edj.catalogos.repository.ReglaVariableRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/** Solo lectura. */
@Service
public class ReglaVariableService extends ConsultaService<ReglaVariable, ReglaVariableDto> {

    public ReglaVariableService(ReglaVariableRepository repositorio) {
        super(repositorio, new Listado(Map.of("id_variable", "idVariable", "id_modelo_version", "idModeloVersion"), List.of("desMensaje"), Sort.by("id")));
    }

    @Override
    protected ReglaVariableDto aDto(ReglaVariable e) {
        return ReglaVariableDto.de(e);
    }
}
