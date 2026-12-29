package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.request.ModeloProcesalRequest;
import mx.gob.imss.edj.catalogos.dto.response.ModeloProcesalDto;
import mx.gob.imss.edj.catalogos.entity.ModeloProcesal;
import mx.gob.imss.edj.catalogos.repository.ModeloProcesalRepository;
import mx.gob.imss.edj.catalogos.exception.IntentionalException;
import mx.gob.imss.edj.catalogos.repository.MateriaRepository;
import mx.gob.imss.edj.catalogos.repository.ParticipacionImssRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ModeloProcesalService extends CatalogoService<ModeloProcesal, ModeloProcesalRequest, ModeloProcesalDto> {

    private final MateriaRepository materias;
    private final ParticipacionImssRepository participaciones;

    public ModeloProcesalService(ModeloProcesalRepository repositorio, MateriaRepository materias, ParticipacionImssRepository participaciones) {
        super(repositorio, new Listado(Map.of("id_materia", "idMateria", "id_participacion_imss", "idParticipacionImss"), List.of("cveModelo", "nomModelo"), Sort.by("id")));
        this.materias = materias;
        this.participaciones = participaciones;
    }

    @Override
    protected ModeloProcesalDto aDto(ModeloProcesal e) {
        return ModeloProcesalDto.de(e);
    }

    @Override
    protected ModeloProcesal nueva() {
        return new ModeloProcesal();
    }

    @Override
    protected void aplicar(ModeloProcesal e, ModeloProcesalRequest r, boolean nuevo) {
        e.setCveModelo(fijo(nuevo, "cve_modelo", e.getCveModelo(), mayusculas(r.cveModelo())));
        e.setNomModelo(limpiar(r.nomModelo()));
        e.setIdMateria(r.idMateria());
        e.setIdParticipacionImss(r.idParticipacionImss());
        e.setFecVigenciaInicio(r.fecVigenciaInicio());
        e.setFecVigenciaFin(r.fecVigenciaFin());
    }

    @Override
    protected Integer versionActual(ModeloProcesal e) {
        return e.getNumVersionRegistro();
    }

    @Override
    protected Integer versionSolicitada(ModeloProcesalRequest r) {
        return r.numVersionRegistro();
    }

    @Override
    protected void validar(ModeloProcesal e, boolean nuevo) {
        activo(materias, e.getIdMateria(), "id_materia");
        activo(participaciones, e.getIdParticipacionImss(), "id_participacion_imss");
        vigencia(e.getFecVigenciaInicio(), e.getFecVigenciaFin());
    }

    /** La base exige des_motivo_baja en la baja y vacio mientras el modelo esta activo. */
    @Override
    protected void antesDeBaja(ModeloProcesal e, String motivo) {
        String limpio = limpiar(motivo);
        if (limpio == null || limpio.length() > 500) {
            throw IntentionalException.badRequest("Indique el «motivo» de la baja (máximo 500 caracteres).");
        }
        e.setDesMotivoBaja(limpio);
    }

    @Override
    protected void antesDeReactivar(ModeloProcesal e) {
        e.setDesMotivoBaja(null);
    }
}
