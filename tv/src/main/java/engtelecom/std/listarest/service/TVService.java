package engtelecom.std.listarest.service;

import org.springframework.stereotype.Component;

import engtelecom.std.listarest.entities.TV;

@Component 
public class TVService {
    final private TV tv = new TV(0, 10, true);

    public TV alterarCanal(int canal){
        tv.setCanal(canal);
        return tv;
    }

    public TV alterarVolume(int volume){
        tv.setVolume(volume);
        return tv;
    }

    public TV alterarEstado(boolean estado){
        tv.setLigada(estado);
        return tv;
    }

    // Volume da TV é no máximo até 100
    public boolean validaVolume(int volume){  
        return !(volume < 0 || volume > 100);
    }

    // Canal deve ser um número maior ou igual a 0
    public boolean validaCanal(int canal){  
        return canal >= 0;
    }

    public TV getTV(){
        return tv;
    }
}
