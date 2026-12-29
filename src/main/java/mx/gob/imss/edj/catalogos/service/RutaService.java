package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.response.RutaDto;
import mx.gob.imss.edj.catalogos.entity.Ruta;
import mx.gob.imss.edj.catalogos.repository.RutaRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/** Solo lectura. */
@Service
public class RutaService extends ConsultaService<Ruta, RutaDto> {

    public RutaService(RutaRepository repositorio) {
        super(repositorio, new Listado(Map.of("id_etapa_origen", "idEtapaOrigen", "id_modelo_version", "idModeloVersion"), List.of("desPregunta", "desResultado"), Sort.by("numOrden", "id")));
    }

    @Override
    protected RutaDto aDto(Ruta e) {
        return RutaDto.de(e);
    }
}
