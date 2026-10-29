package engtelecom.std.listarest.service;
import engtelecom.std.listarest.entities.Lampada;
import org.springframework.stereotype.Component;

@Component
public class LampadaService {
    Lampada lampada = new Lampada(100, true);

    public void atualizarBrilho(int brilho){
        lampada.setBrilho(brilho);
    }

    public void atualizarEstado(boolean estado){
        lampada.setEstado(estado);
    }

    public boolean verEstado(){
        return lampada.getEstado();
    }

    public Lampada getLampada(){
        return lampada;
    }
}
