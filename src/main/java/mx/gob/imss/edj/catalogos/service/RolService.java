package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.request.RolRequest;
import mx.gob.imss.edj.catalogos.dto.response.RolDto;
import mx.gob.imss.edj.catalogos.entity.Rol;
import mx.gob.imss.edj.catalogos.repository.RolRepository;
import mx.gob.imss.edj.catalogos.exception.IntentionalException;
import mx.gob.imss.edj.catalogos.security.CodigoRol;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class RolService extends CatalogoService<Rol, RolRequest, RolDto> {

    public RolService(RolRepository repositorio) {
        super(repositorio, new Listado(Map.of(), List.of("cveRol", "desRol"), Sort.by("numOrden", "id")));
    }

    @Override
    protected RolDto aDto(Rol e) {
        return RolDto.de(e);
    }

    @Override
    protected Rol nueva() {
        return new Rol();
    }

    @Override
    protected void aplicar(Rol e, RolRequest r, boolean nuevo) {
        e.setCveRol(fijo(nuevo, "cve_rol", e.getCveRol(), mayusculas(r.cveRol())));
        e.setDesRol(limpiar(r.desRol()));
        if (r.indAmbitoNacional() != null) {
            e.setIndAmbitoNacional(r.indAmbitoNacional());
        }
        if (r.numOrden() != null) {
            e.setNumOrden(r.numOrden());
        }
    }

    @Override
    protected void antesDeBaja(Rol e, String motivo) {
        if (CodigoRol.ADMIN.equals(e.getCveRol())) {
            throw IntentionalException.conflict("El rol ADMIN no se puede dar de baja.");
        }
    }
}
