package engtelecom.std.listarest.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class BrilhoInvalidoException extends RuntimeException{
    public BrilhoInvalidoException(int brilho){
        super("O brilho da lâmpada deve estar entre 0 e 100.");
    }
}
