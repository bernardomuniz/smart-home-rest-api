package engtelecom.std.listarest.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
public class CanalInvalidoException extends RuntimeException{
    public CanalInvalidoException(int canal){
        super("O canal da TV não pode ser negativo.");
    }
}
