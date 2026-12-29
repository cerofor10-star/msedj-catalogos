package mx.gob.imss.edj.catalogos.config;

import jakarta.servlet.DispatcherType;
import jakarta.servlet.http.HttpServletResponse;
import mx.gob.imss.edj.catalogos.helpers.HelpersResponseService;
import mx.gob.imss.edj.catalogos.helpers.MensajesRespuesta;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimValidator;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtValidators;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import tools.jackson.databind.json.JsonMapper;

import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.ZoneId;
import java.util.Base64;
import java.util.List;

/** API sin estado. Acepta solo tokens de acceso HS256 emitidos por msedj-login. */
@Configuration(proxyBeanMethods = false)
@EnableMethodSecurity
public class SeguridadConfig {

    @Bean
    public Clock reloj() {
        return Clock.system(ZoneId.of("America/Mexico_City"));
    }

    @Bean
    public JwtDecoder decodificadorJwt(@Value("${edj.jwt.secreto}") String secreto,
                                       @Value("${edj.jwt.emisor}") String emisor) {
        byte[] clave = Base64.getDecoder().decode(secreto.strip());
        NimbusJwtDecoder decodificador = NimbusJwtDecoder.withSecretKey(new SecretKeySpec(clave, "HmacSHA256"))
                .macAlgorithm(MacAlgorithm.HS256)
                .build();
        // Un refresh token (tipo=refresh) nunca se acepta como token de acceso.
        decodificador.setJwtValidator(new DelegatingOAuth2TokenValidator<Jwt>(
                JwtValidators.createDefaultWithIssuer(emisor),
                new JwtClaimValidator<String>("tipo", "acceso"::equals)));
        return decodificador;
    }

    @Bean
    public SecurityFilterChain cadenaSeguridad(HttpSecurity http, HelpersResponseService helpers, JsonMapper mapper)
            throws Exception {
        var autoridades = new JwtGrantedAuthoritiesConverter();
        autoridades.setAuthoritiesClaimName("roles");
        autoridades.setAuthorityPrefix("ROLE_");
        var convertidor = new JwtAuthenticationConverter();
        convertidor.setJwtGrantedAuthoritiesConverter(autoridades);

        return http
                .csrf(AbstractHttpConfigurer::disable)
                .cors(Customizer.withDefaults())
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(r -> r
                        .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                        .requestMatchers("/actuator/health/**", "/actuator/info").permitAll()
                        .requestMatchers("/v3/api-docs/**", "/swagger-ui", "/swagger-ui/**", "/swagger-ui.html").permitAll()
                        .anyRequest().authenticated())
                .oauth2ResourceServer(o -> o
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(convertidor))
                        .authenticationEntryPoint((pet, resp, ex) ->
                                escribir(resp, mapper, helpers, HttpStatus.UNAUTHORIZED, MensajesRespuesta.NO_AUTENTICADO))
                        .accessDeniedHandler((pet, resp, ex) ->
                                escribir(resp, mapper, helpers, HttpStatus.FORBIDDEN, MensajesRespuesta.NO_AUTORIZADO)))
                .build();
    }

    private static void escribir(HttpServletResponse respuesta, JsonMapper mapper, HelpersResponseService helpers,
                                 HttpStatus estado, String mensaje) throws IOException {
        respuesta.setStatus(estado.value());
        respuesta.setContentType(MediaType.APPLICATION_JSON_VALUE);
        respuesta.setCharacterEncoding(StandardCharsets.UTF_8.name());
        respuesta.getOutputStream().write(mapper.writeValueAsBytes(helpers.buildError(mensaje, estado)));
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource(@Value("${edj.cors.origenes-permitidos}") List<String> origenes) {
        var configuracion = new CorsConfiguration();
        configuracion.setAllowedOrigins(origenes);
        configuracion.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        configuracion.setAllowedHeaders(List.of("Authorization", "Content-Type", "Accept"));
        var fuente = new UrlBasedCorsConfigurationSource();
        fuente.registerCorsConfiguration("/api/**", configuracion);
        return fuente;
    }
}
