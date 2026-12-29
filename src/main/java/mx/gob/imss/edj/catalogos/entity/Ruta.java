package mx.gob.imss.edj.catalogos.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Immutable;
import java.time.LocalDate;
import java.util.UUID;

/** Tabla edjbdds.edjc_ruta. */
@Entity
@Immutable
@Table(name = "edjc_ruta")
@AttributeOverride(name = "id", column = @Column(name = "id_ruta"))
@Getter
@Setter
public class Ruta extends EntidadCatalogo {

    @Column(name = "id_etapa_origen")
    private Long idEtapaOrigen;

    @Column(name = "id_modelo_version")
    private Long idModeloVersion;

    @Column(name = "cve_linaje")
    private UUID cveLinaje;

    @Column(name = "num_orden")
    private Integer numOrden;

    @Column(name = "tip_ruta", length = 30)
    private String tipRuta;

    @Column(name = "tip_evaluacion", length = 30)
    private String tipEvaluacion;

    @Column(name = "des_pregunta", length = 300)
    private String desPregunta;

    @Column(name = "id_variable_evaluada")
    private Long idVariableEvaluada;

    @Column(name = "tip_variable_evaluada", length = 30)
    private String tipVariableEvaluada;

    @Column(name = "tip_operador", length = 30)
    private String tipOperador;

    @Column(name = "des_valor_comparacion", length = 200)
    private String desValorComparacion;

    @Column(name = "id_etapa_destino")
    private Long idEtapaDestino;

    @Column(name = "id_modelo_destino")
    private Long idModeloDestino;

    @Column(name = "id_etapa_continuacion")
    private Long idEtapaContinuacion;

    @Column(name = "id_etapa_retorno")
    private Long idEtapaRetorno;

    @Column(name = "id_modelo_retorno")
    private Long idModeloRetorno;

    @Column(name = "cve_linaje_etapa_retorno")
    private UUID cveLinajeEtapaRetorno;

    @Column(name = "des_resultado", length = 200)
    private String desResultado;

    @Column(name = "fec_vigencia_inicio")
    private LocalDate fecVigenciaInicio;

    @Column(name = "fec_vigencia_fin")
    private LocalDate fecVigenciaFin;
}
