package engtelecom.std.listarest.exceptions;

public class BrilhoInvalidoException extends RuntimeException{
    public BrilhoInvalidoException(int brilho){
        super("O brilho da lâmpada deve estar entre 0 e 100.");
    }
}
