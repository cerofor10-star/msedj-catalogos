package mx.gob.imss.edj.catalogos.service;

import mx.gob.imss.edj.catalogos.dto.request.CatalogoItemRequest;
import mx.gob.imss.edj.catalogos.dto.request.MateriaRequest;
import mx.gob.imss.edj.catalogos.entity.CatalogoGenerico;
import mx.gob.imss.edj.catalogos.entity.CatalogoCampo;
import mx.gob.imss.edj.catalogos.entity.Materia;
import mx.gob.imss.edj.catalogos.entity.ModeloProcesal;
import mx.gob.imss.edj.catalogos.entity.Rol;
import mx.gob.imss.edj.catalogos.exception.IntentionalException;
import mx.gob.imss.edj.catalogos.repository.CatalogoCampoRepository;
import mx.gob.imss.edj.catalogos.repository.CatalogoItemRepository;
import mx.gob.imss.edj.catalogos.repository.CatalogoGenericoRepository;
import mx.gob.imss.edj.catalogos.repository.MateriaRepository;
import mx.gob.imss.edj.catalogos.repository.ModeloProcesalRepository;
import mx.gob.imss.edj.catalogos.repository.ParticipacionImssRepository;
import mx.gob.imss.edj.catalogos.repository.RolRepository;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.Clock;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ReglasTest {

    private final MateriaRepository materias = mock(MateriaRepository.class);

    private static <S> S conReloj(S servicio) {
        ReflectionTestUtils.setField(servicio, "reloj", Clock.systemUTC());
        return servicio;
    }

    private static void responde(Runnable accion, HttpStatus estado) {
        assertThatThrownBy(accion::run).isInstanceOfSatisfying(IntentionalException.class,
                ex -> assertThat(ex.getEstado()).isEqualTo(estado));
    }

    private Materia materia() {
        var e = new Materia();
        e.setId(1L);
        e.setCveMateria("LABORAL");
        e.setDesMateria("Laboral");
        when(materias.findById(1L)).thenReturn(Optional.of(e));
        when(materias.saveAndFlush(any())).thenAnswer(i -> i.getArgument(0));
        return e;
    }

    @Test
    void laBajaYLaReactivacionMuevenLosTresCamposJuntos() {
        Materia e = materia();
        MateriaService servicio = conReloj(new MateriaService(materias));

        servicio.darDeBaja(1L, null);
        assertThat(e.getIndActivo()).isFalse();
        assertThat(e.getStpBaja()).isNotNull();
        assertThat(e.getRefUsuarioBaja()).isNotNull();
        assertThat(e.getRefUsuarioModifica()).isNotNull();

        servicio.reactivar(1L);
        assertThat(e.getIndActivo()).isTrue();
        assertThat(e.getStpBaja()).isNull();
        assertThat(e.getRefUsuarioBaja()).isNull();
    }

    @Test
    void laEdicionExigeLaVersionVigenteYNoCambiaLaClave() {
        materia();
        MateriaService servicio = conReloj(new MateriaService(materias));

        responde(() -> servicio.actualizar(1L, new MateriaRequest("LABORAL", "x", null, null)), HttpStatus.BAD_REQUEST);
        responde(() -> servicio.actualizar(1L, new MateriaRequest("LABORAL", "x", null, 7)), HttpStatus.CONFLICT);
        responde(() -> servicio.actualizar(1L, new MateriaRequest("OTRA", "x", null, 1)), HttpStatus.BAD_REQUEST);
        assertThat(servicio.actualizar(1L, new MateriaRequest("laboral", "Nueva", null, 1)).desMateria())
                .isEqualTo("Nueva");
    }

    @Test
    void elRolAdminNoSeDaDeBaja() {
        var roles = mock(RolRepository.class);
        var admin = new Rol();
        admin.setCveRol("ADMIN");
        when(roles.findById(4L)).thenReturn(Optional.of(admin));

        responde(() -> new RolService(roles).darDeBaja(4L, null), HttpStatus.CONFLICT);
    }

    @Test
    void laBajaDeUnModeloExigeMotivo() {
        var modelos = mock(ModeloProcesalRepository.class);
        when(modelos.findById(1L)).thenReturn(Optional.of(new ModeloProcesal()));
        var servicio = new ModeloProcesalService(modelos, materias, mock(ParticipacionImssRepository.class));

        responde(() -> servicio.darDeBaja(1L, " "), HttpStatus.BAD_REQUEST);
    }

    @Test
    void losAtributosDeUnItemSeValidanContraLosCampos() {
        var catalogos = mock(CatalogoGenericoRepository.class);
        var campos = mock(CatalogoCampoRepository.class);
        var items = mock(CatalogoItemRepository.class);
        var catalogo = new CatalogoGenerico();
        catalogo.setCveCatalogo("AUTORIDADES");
        var tipo = new CatalogoCampo();
        tipo.setNomCampo("tipo");
        tipo.setTipDato("TEXTO");
        tipo.setIndObligatorio(true);
        when(catalogos.findById(1L)).thenReturn(Optional.of(catalogo));
        when(campos.findByIdCatalogoAndIndActivoTrue(1L)).thenReturn(List.of(tipo));
        when(items.saveAndFlush(any())).thenAnswer(i -> i.getArgument(0));
        CatalogoItemService servicio = conReloj(new CatalogoItemService(items, catalogos, campos));

        responde(() -> servicio.crear(item(Map.of())), HttpStatus.BAD_REQUEST);
        responde(() -> servicio.crear(item(Map.of("tipo", 3))), HttpStatus.BAD_REQUEST);
        responde(() -> servicio.crear(item(Map.of("tipo", "x", "otro", "y"))), HttpStatus.BAD_REQUEST);
        assertThat(servicio.crear(item(Map.of("tipo", "Juzgado"))).cveCatalogo()).isEqualTo("AUTORIDADES");
    }

    private static CatalogoItemRequest item(Map<String, Object> atributos) {
        return new CatalogoItemRequest(1L, "A1", "Uno", atributos, null, null);
    }
}
