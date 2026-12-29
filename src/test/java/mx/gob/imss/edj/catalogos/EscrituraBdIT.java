package mx.gob.imss.edj.catalogos;

import mx.gob.imss.edj.catalogos.dto.request.*;
import mx.gob.imss.edj.catalogos.service.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Ejercita alta, edicion, baja y reactivacion de cada catalogo escribible contra la base real, dentro de una
 * transaccion que SIEMPRE se revierte (solo avanzan las secuencias de las llaves).
 * Correr a mano: EDJ_PRUEBAS_ESCRITURA=true mvn test -Dtest=EscrituraBdIT
 */
@SpringBootTest
@Transactional
@EnabledIfEnvironmentVariable(named = "EDJ_PRUEBAS_ESCRITURA", matches = "true")
class EscrituraBdIT {

    @Autowired MateriaService materias;
    @Autowired ParticipacionImssService participaciones;
    @Autowired OrigenDocumentoService origenes;
    @Autowired EstadoAgendaService estados;
    @Autowired ModalidadAgendaService modalidades;
    @Autowired PrioridadAgendaService prioridades;
    @Autowired ServicioInstitucionalService servicios;
    @Autowired OoadService ooad;
    @Autowired RolService roles;
    @Autowired PermisoService permisos;
    @Autowired RolPermisoService rolesPermisos;
    @Autowired CatalogoGenericoService genericos;
    @Autowired CatalogoCampoService campos;
    @Autowired CatalogoItemService items;
    @Autowired CalendarioService calendarios;
    @Autowired DiaInhabilService dias;
    @Autowired ModeloProcesalService modelos;

    private static <R, D> D ciclo(mx.gob.imss.edj.catalogos.service.CatalogoService<?, R, D> servicio, R alta, R cambio,
                                  java.util.function.Function<D, Long> id) {
        D creado = servicio.crear(alta);
        Long llave = id.apply(creado);
        servicio.actualizar(llave, cambio);
        servicio.darDeBaja(llave, "prueba");
        return servicio.reactivar(llave);
    }

    @Test
    void cicloCompletoDeCadaCatalogo() {
        var materia = ciclo(materias, new MateriaRequest("ZZ_M", "d", null, null),
                new MateriaRequest("ZZ_M", "d2", (short) 9, 1), d -> d.idMateria());
        var participacion = ciclo(participaciones, new ParticipacionImssRequest("ZZ_P", "d", null, null),
                new ParticipacionImssRequest("ZZ_P", "d2", null, 1), d -> d.idParticipacionImss());
        ciclo(origenes, new OrigenDocumentoRequest("ZZ_O", "d", null, null),
                new OrigenDocumentoRequest("ZZ_O", "d2", null, 1), d -> d.idOrigenDocumento());
        ciclo(estados, new EstadoAgendaRequest("ZZ_E", "d", null, null, null),
                new EstadoAgendaRequest("ZZ_E", "d2", true, null, 1), d -> d.idEstadoAgenda());
        ciclo(modalidades, new ModalidadAgendaRequest("ZZ_MO", "d", null, null),
                new ModalidadAgendaRequest("ZZ_MO", "d2", null, 1), d -> d.idModalidadAgenda());
        ciclo(prioridades, new PrioridadAgendaRequest("ZZ_PR", "d", null, null),
                new PrioridadAgendaRequest("ZZ_PR", "d2", null, 1), d -> d.idPrioridadAgenda());
        ciclo(servicios, new ServicioInstitucionalRequest("ZZ_S", "d", null, null),
                new ServicioInstitucionalRequest("ZZ_S", "d2", null, 1), d -> d.idServicioInstitucional());
        ciclo(ooad, new OoadRequest("ZZ_OOAD", "n", null, null), new OoadRequest("ZZ_OOAD", "n2", null, 1), d -> d.idOoad());
        var rol = ciclo(roles, new RolRequest("ZZ_R", "d", null, null), new RolRequest("ZZ_R", "d2", null, null), d -> d.idRol());
        var permiso = ciclo(permisos, new PermisoRequest("ZZ_PE", "d", null), new PermisoRequest("ZZ_PE", "d2", null), d -> d.idPermiso());
        ciclo(rolesPermisos, new RolPermisoRequest(rol.idRol(), permiso.idPermiso()), new RolPermisoRequest(rol.idRol(), permiso.idPermiso()), d -> d.idRolPermiso());

        var catalogo = ciclo(genericos, new CatalogoGenericoRequest("ZZ_C", "n", null, null),
                new CatalogoGenericoRequest("ZZ_C", "n2", "des", 1), d -> d.idCatalogo());
        ciclo(campos, new CatalogoCampoRequest(catalogo.idCatalogo(), "extra", "NUMERO", null, null, null, null, null, null),
                new CatalogoCampoRequest(catalogo.idCatalogo(), "extra", "NUMERO", null, true, null, null, null, 1), d -> d.idCatalogoCampo());
        var item = ciclo(items, new CatalogoItemRequest(catalogo.idCatalogo(), "i1", "uno", Map.of("extra", 1), null, null),
                new CatalogoItemRequest(catalogo.idCatalogo(), "i1", "dos", Map.of("extra", 2), null, 1), d -> d.idCatalogoItem());
        assertThat(item.desAtributos()).containsEntry("extra", 2);

        var calendario = ciclo(calendarios, new CalendarioRequest("ZZ_CAL", "n", null, null, null, null),
                new CalendarioRequest("ZZ_CAL", "n2", null, "j", false, 1), d -> d.idCalendario());
        ciclo(dias, new DiaInhabilRequest(calendario.idCalendario(), LocalDate.of(2099, 1, 1), "m", null),
                new DiaInhabilRequest(calendario.idCalendario(), LocalDate.of(2099, 1, 1), "m2", 1), d -> d.idDiaInhabil());
        var modelo = ciclo(modelos,
                new ModeloProcesalRequest("ZZ_MP", "n", materia.idMateria(), participacion.idParticipacionImss(), LocalDate.of(2099, 1, 1), null, null),
                new ModeloProcesalRequest("ZZ_MP", "n2", materia.idMateria(), participacion.idParticipacionImss(), LocalDate.of(2099, 1, 1), null, 1),
                d -> d.idModeloProcesal());
        assertThat(modelo.indActivo()).isTrue();
    }
}
