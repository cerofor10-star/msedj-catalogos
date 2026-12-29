package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.response.EtapaServicioDto;
import mx.gob.imss.edj.catalogos.entity.EtapaServicio;
import mx.gob.imss.edj.catalogos.repository.EtapaServicioRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/** Solo lectura. */
@Service
public class EtapaServicioService extends ConsultaService<EtapaServicio, EtapaServicioDto> {

    public EtapaServicioService(EtapaServicioRepository repositorio) {
        super(repositorio, new Listado(Map.of("id_etapa", "idEtapa"), List.of(), Sort.by("id")));
    }

    @Override
    protected EtapaServicioDto aDto(EtapaServicio e) {
        return EtapaServicioDto.de(e);
    }
}
