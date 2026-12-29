package mx.gob.imss.edj.catalogos.dto.response;

/** Sobre institucional; camelCase y sin anotar. */
public record ResponseServiceDto(String businessMessage, Object data, boolean success, int code) {
}
