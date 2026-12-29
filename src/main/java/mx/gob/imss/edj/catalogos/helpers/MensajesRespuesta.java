package mx.gob.imss.edj.catalogos.helpers;

public final class MensajesRespuesta {

    public static final String CONSULTA_EXITOSA = "Consulta exitosa.";
    public static final String REGISTRO_CREADO = "Registro creado.";
    public static final String REGISTRO_ACTUALIZADO = "Registro actualizado.";
    public static final String REGISTRO_BAJA = "Registro dado de baja.";
    public static final String REGISTRO_REACTIVADO = "Registro reactivado.";
    public static final String SOLICITUD_INVALIDA = "La solicitud no es válida.";
    public static final String NO_AUTENTICADO = "Se requiere autenticación.";
    public static final String NO_AUTORIZADO = "No cuenta con permisos para realizar la operación.";
    public static final String DUPLICADO = "Ya existe un registro con esos datos (puede estar dado de baja).";
    public static final String CONFLICTO = "La operación entra en conflicto con el estado actual del registro.";
    public static final String MODIFICADO_POR_OTRO = "El registro fue modificado por otro usuario. Vuelva a consultarlo.";
    public static final String ERROR_INTERNO = "Ocurrió un error interno. Intente más tarde.";

    private MensajesRespuesta() {
    }
}
