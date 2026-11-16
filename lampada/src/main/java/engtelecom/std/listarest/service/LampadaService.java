package engtelecom.std.listarest.service;
import org.springframework.stereotype.Component;

import engtelecom.std.listarest.entities.Lampada;

@Component
public class LampadaService {
    Lampada lampada = new Lampada(100, true);

    public void atualizarBrilho(int brilho){
        lampada.setBrilho(brilho);
    }

    public void ligarLampada(){
        lampada.setLigada(true);
    }

    public void desligarLampada(){
        lampada.setLigada(false);
    }

    public boolean verEstado(){
        return lampada.isLigada();
    }

    public boolean validaBrilho(int brilho){
        
        if(brilho < 0 || brilho > 100){
            return false;
        }
        return true;
    }

    public Lampada getLampada(){
        return lampada;
    }
}
