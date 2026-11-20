package engtelecom.std.listarest.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus (HttpStatus.NOT_FOUND)
public class AmbienteNaoEncontradoException extends RuntimeException{
    
    public AmbienteNaoEncontradoException(String nome){
        super("Não foi possível encontrar o ambiente \"" + nome + "\"");
    }
}

