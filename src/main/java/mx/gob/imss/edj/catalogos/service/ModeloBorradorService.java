package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.response.ModeloBorradorDto;
import mx.gob.imss.edj.catalogos.entity.ModeloBorrador;
import mx.gob.imss.edj.catalogos.repository.ModeloBorradorRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/** Solo lectura. */
@Service
public class ModeloBorradorService extends ConsultaService<ModeloBorrador, ModeloBorradorDto> {

    public ModeloBorradorService(ModeloBorradorRepository repositorio) {
        super(repositorio, new Listado(Map.of("id_modelo_procesal", "idModeloProcesal", "tip_estado", "tipEstado"), List.of(), Sort.by("id")));
    }

    @Override
    protected ModeloBorradorDto aDto(ModeloBorrador e) {
        return ModeloBorradorDto.de(e);
    }
}
