package engtelecom.std.listarest.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
public class VolumeInvalidoException extends RuntimeException{
    public VolumeInvalidoException(int volume){
        super("O volume da TV deve estar entre 0 e 100.");
    }
}
