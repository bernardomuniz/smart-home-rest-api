package engtelecom.std.listarest.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus (HttpStatus.NOT_FOUND)
public class DispositivoNaoEncontradoException extends RuntimeException{
    
    public DispositivoNaoEncontradoException(long id){
        super("Não foi possível encontrar o dispositivo com o id: " + id);
    }
}
