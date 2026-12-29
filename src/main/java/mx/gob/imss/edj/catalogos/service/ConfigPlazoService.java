package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.response.ConfigPlazoDto;
import mx.gob.imss.edj.catalogos.entity.ConfigPlazo;
import mx.gob.imss.edj.catalogos.repository.ConfigPlazoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/** Solo lectura. */
@Service
public class ConfigPlazoService extends ConsultaService<ConfigPlazo, ConfigPlazoDto> {

    public ConfigPlazoService(ConfigPlazoRepository repositorio) {
        super(repositorio, new Listado(Map.of("id_variable", "idVariable", "id_modelo_version", "idModeloVersion"), List.of(), Sort.by("id")));
    }

    @Override
    protected ConfigPlazoDto aDto(ConfigPlazo e) {
        return ConfigPlazoDto.de(e);
    }
}
