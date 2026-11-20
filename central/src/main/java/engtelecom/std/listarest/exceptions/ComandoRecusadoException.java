package engtelecom.std.listarest.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
public class ComandoRecusadoException extends RuntimeException{
    public ComandoRecusadoException(String mensagem){
        super(mensagem);
    }
}
