package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.response.ModeloVersionDto;
import mx.gob.imss.edj.catalogos.entity.ModeloVersion;
import mx.gob.imss.edj.catalogos.repository.ModeloVersionRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/** Solo lectura. */
@Service
public class ModeloVersionService extends ConsultaService<ModeloVersion, ModeloVersionDto> {

    public ModeloVersionService(ModeloVersionRepository repositorio) {
        super(repositorio, new Listado(Map.of("id_modelo_procesal", "idModeloProcesal", "tip_estado", "tipEstado"), List.of(), Sort.by("numVersion", "id")));
    }

    @Override
    protected ModeloVersionDto aDto(ModeloVersion e) {
        return ModeloVersionDto.de(e);
    }
}
