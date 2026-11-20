package engtelecom.std.listarest.exceptions;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus (HttpStatus.CONFLICT)
public class AmbienteDuplicadoException extends RuntimeException{
    public AmbienteDuplicadoException(String nome){
        super("Já existe um ambiente chamado \"" + nome + "\"");
    }
}
