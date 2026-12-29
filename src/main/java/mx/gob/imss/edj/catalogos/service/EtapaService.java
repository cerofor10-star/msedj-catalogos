package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.response.EtapaDto;
import mx.gob.imss.edj.catalogos.entity.Etapa;
import mx.gob.imss.edj.catalogos.repository.EtapaRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/** Solo lectura. */
@Service
public class EtapaService extends ConsultaService<Etapa, EtapaDto> {

    public EtapaService(EtapaRepository repositorio) {
        super(repositorio, new Listado(Map.of("id_modelo_version", "idModeloVersion", "id_modelo_procesal", "idModeloProcesal", "id_rol_responsable", "idRolResponsable"), List.of("nomEtapa"), Sort.by("numOrden", "id")));
    }

    @Override
    protected EtapaDto aDto(Etapa e) {
        return EtapaDto.de(e);
    }
}
