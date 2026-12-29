package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.response.DocumentoRequeridoDto;
import mx.gob.imss.edj.catalogos.entity.DocumentoRequerido;
import mx.gob.imss.edj.catalogos.repository.DocumentoRequeridoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/** Solo lectura. */
@Service
public class DocumentoRequeridoService extends ConsultaService<DocumentoRequerido, DocumentoRequeridoDto> {

    public DocumentoRequeridoService(DocumentoRequeridoRepository repositorio) {
        super(repositorio, new Listado(Map.of("id_etapa", "idEtapa"), List.of("nomDocumento"), Sort.by("numOrden", "id")));
    }

    @Override
    protected DocumentoRequeridoDto aDto(DocumentoRequerido e) {
        return DocumentoRequeridoDto.de(e);
    }
}
