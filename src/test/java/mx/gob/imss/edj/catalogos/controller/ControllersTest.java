package mx.gob.imss.edj.catalogos.controller;

import mx.gob.imss.edj.catalogos.config.SeguridadConfig;
import mx.gob.imss.edj.catalogos.dto.response.PageResponseDto;
import mx.gob.imss.edj.catalogos.exception.IntentionalException;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.service.MateriaService;
import mx.gob.imss.edj.catalogos.service.ParticipacionImssService;
import mx.gob.imss.edj.catalogos.service.OrigenDocumentoService;
import mx.gob.imss.edj.catalogos.service.EstadoAgendaService;
import mx.gob.imss.edj.catalogos.service.ModalidadAgendaService;
import mx.gob.imss.edj.catalogos.service.PrioridadAgendaService;
import mx.gob.imss.edj.catalogos.service.ServicioInstitucionalService;
import mx.gob.imss.edj.catalogos.service.OoadService;
import mx.gob.imss.edj.catalogos.service.RolService;
import mx.gob.imss.edj.catalogos.service.PermisoService;
import mx.gob.imss.edj.catalogos.service.RolPermisoService;
import mx.gob.imss.edj.catalogos.service.CatalogoGenericoService;
import mx.gob.imss.edj.catalogos.service.CatalogoCampoService;
import mx.gob.imss.edj.catalogos.service.CatalogoItemService;
import mx.gob.imss.edj.catalogos.service.CalendarioService;
import mx.gob.imss.edj.catalogos.service.DiaInhabilService;
import mx.gob.imss.edj.catalogos.service.ModeloProcesalService;
import mx.gob.imss.edj.catalogos.service.ModeloVersionService;
import mx.gob.imss.edj.catalogos.service.ModeloBorradorService;
import mx.gob.imss.edj.catalogos.service.EtapaService;
import mx.gob.imss.edj.catalogos.service.EtapaServicioService;
import mx.gob.imss.edj.catalogos.service.DocumentoRequeridoService;
import mx.gob.imss.edj.catalogos.service.VariableService;
import mx.gob.imss.edj.catalogos.service.ReglaVariableService;
import mx.gob.imss.edj.catalogos.service.ConfigPlazoService;
import mx.gob.imss.edj.catalogos.service.RutaService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.RequestPostProcessor;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest
@Import({SeguridadConfig.class, HelpersResponseService.class})
@TestPropertySource(properties = {
        "edj.jwt.secreto=MDEyMzQ1Njc4OWFiY2RlZjAxMjM0NTY3ODlhYmNkZWY=",
        "edj.jwt.emisor=msedj-login",
        "edj.cors.origenes-permitidos=http://localhost:4200"})
@MockitoBean(types = {
        MateriaService.class,
        ParticipacionImssService.class,
        OrigenDocumentoService.class,
        EstadoAgendaService.class,
        ModalidadAgendaService.class,
        PrioridadAgendaService.class,
        ServicioInstitucionalService.class,
        OoadService.class,
        RolService.class,
        PermisoService.class,
        RolPermisoService.class,
        CatalogoGenericoService.class,
        CatalogoCampoService.class,
        CatalogoItemService.class,
        CalendarioService.class,
        DiaInhabilService.class,
        ModeloProcesalService.class,
        ModeloVersionService.class,
        ModeloBorradorService.class,
        EtapaService.class,
        EtapaServicioService.class,
        DocumentoRequeridoService.class,
        VariableService.class,
        ReglaVariableService.class,
        ConfigPlazoService.class,
        RutaService.class})
class ControllersTest {

    private static final String BASE = "/api/v1/catalogos/";

    @Autowired MockMvc mockMvc;
    @Autowired MateriaService materias;

    static List<String> escribibles() {
        return List.of(
                "materias",
                "participaciones-imss",
                "origenes-documento",
                "estados-agenda",
                "modalidades-agenda",
                "prioridades-agenda",
                "servicios-institucionales",
                "ooad",
                "roles",
                "permisos",
                "roles-permisos",
                "genericos",
                "genericos-campos",
                "genericos-items",
                "calendarios",
                "dias-inhabiles",
                "modelos-procesales");
    }

    static List<String> soloLectura() {
        return List.of(
                "modelos-versiones",
                "modelos-borradores",
                "etapas",
                "etapas-servicios",
                "documentos-requeridos",
                "variables",
                "reglas-variable",
                "config-plazos",
                "rutas");
    }

    static Stream<String> todos() {
        return Stream.concat(escribibles().stream(), soloLectura().stream());
    }

    private static RequestPostProcessor tokenCon(String rol) {
        return jwt().authorities(new SimpleGrantedAuthority("ROLE_" + rol));
    }

    @ParameterizedTest
    @MethodSource("todos")
    void sinTokenResponde401(String ruta) throws Exception {
        mockMvc.perform(get(BASE + ruta))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.code").value(401));
    }

    @ParameterizedTest
    @MethodSource("todos")
    void rolSinPermisoResponde403(String ruta) throws Exception {
        mockMvc.perform(get(BASE + ruta).with(tokenCon("OTRO")))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.code").value(403));
    }

    @ParameterizedTest
    @MethodSource("todos")
    void cualquierRolFuncionalPuedeListar(String ruta) throws Exception {
        mockMvc.perform(get(BASE + ruta).with(tokenCon("OPERATIVO")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.code").value(200));
    }

    @ParameterizedTest
    @MethodSource("escribibles")
    void soloAdminDaDeBaja(String ruta) throws Exception {
        mockMvc.perform(delete(BASE + ruta + "/1").with(tokenCon("CENTRAL"))).andExpect(status().isForbidden());
        mockMvc.perform(delete(BASE + ruta + "/1").with(tokenCon("ADMIN"))).andExpect(status().isOk());
    }

    @ParameterizedTest
    @MethodSource("soloLectura")
    void losDeSoloLecturaNoAceptanEscritura(String ruta) throws Exception {
        mockMvc.perform(post(BASE + ruta).with(tokenCon("ADMIN"))
                        .contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isMethodNotAllowed())
                .andExpect(jsonPath("$.code").value(405));
    }

    @Test
    void altaRespondeCreado() throws Exception {
        mockMvc.perform(post(BASE + "materias").with(tokenCon("ADMIN"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"cve_materia\":\"X\",\"des_materia\":\"Equis\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value(201));
    }

    @Test
    void altaSinObligatoriosResponde400() throws Exception {
        mockMvc.perform(post(BASE + "materias").with(tokenCon("ADMIN"))
                        .contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400));
    }

    @Test
    void propagaElEstadoDelServicio() throws Exception {
        given(materias.obtener(any())).willThrow(IntentionalException.notFound("No existe el registro 9."));

        mockMvc.perform(get(BASE + "materias/9").with(tokenCon("ADMIN")))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(404));
    }

    @Test
    @SuppressWarnings("unchecked")
    void losFiltrosLleganAlServicio() throws Exception {
        given(materias.listar(anyMap())).willReturn(new PageResponseDto<>(List.of(), 0, 50, 0, 0, true));

        mockMvc.perform(get(BASE + "materias").param("buscar", "amp").param("tamano", "5").with(tokenCon("ADMIN")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.pageSize").value(50));

        ArgumentCaptor<Map<String, String>> captor = ArgumentCaptor.forClass(Map.class);
        then(materias).should().listar(captor.capture());
        assertThat(captor.getValue()).containsEntry("buscar", "amp").containsEntry("tamano", "5");
    }
}
