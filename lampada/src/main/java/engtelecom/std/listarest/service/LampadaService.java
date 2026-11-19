package engtelecom.std.listarest.service;
import org.springframework.stereotype.Component;
import engtelecom.std.listarest.entities.Lampada;

@Component
public class LampadaService {
    final private Lampada lampada = new Lampada(100, true);

    public Lampada atualizarBrilho( int brilho){
        lampada.setBrilho(brilho);
        return lampada;
    }

    public boolean validaBrilho(int brilho){  
        return !(brilho < 0 || brilho > 100);
    }

    public Lampada alterarEstado(boolean estado){
        lampada.setLigada(estado);
        return lampada;
    }

    
    public Lampada getLampada(){
        return lampada;
    }

}
