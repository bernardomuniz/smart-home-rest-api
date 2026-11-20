package engtelecom.std.listarest.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
public class DispositivoIndisponivelException extends RuntimeException{
     public DispositivoIndisponivelException(){
        super("Não foi possível consultar o dispositivo");
    }
}
