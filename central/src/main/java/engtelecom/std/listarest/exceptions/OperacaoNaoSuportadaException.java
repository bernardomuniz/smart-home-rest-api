package engtelecom.std.listarest.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
public class OperacaoNaoSuportadaException extends RuntimeException{
    public OperacaoNaoSuportadaException(String operacao, String tipo ){
        super("Operacao \"" + operacao + "\" nao suportada pelo dispositivo \"" + tipo + "\".");
    }
}
