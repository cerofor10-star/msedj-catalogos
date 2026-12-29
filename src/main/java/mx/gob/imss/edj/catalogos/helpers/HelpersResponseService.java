package mx.gob.imss.edj.catalogos.helpers;

import mx.gob.imss.edj.catalogos.dto.response.ResponseServiceDto;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
public class HelpersResponseService {

    public ResponseServiceDto buildExito(String mensaje, Object datos) {
        return new ResponseServiceDto(mensaje, datos, true, HttpStatus.OK.value());
    }

    public ResponseServiceDto buildCreado(String mensaje, Object datos) {
        return new ResponseServiceDto(mensaje, datos, true, HttpStatus.CREATED.value());
    }

    public ResponseServiceDto buildError(String mensaje, HttpStatus estado) {
        return new ResponseServiceDto(mensaje, null, false, estado.value());
    }
}
