package engtelecom.std.listarest.service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Component;

import engtelecom.std.listarest.entities.Dispositivo;

@Component
public class DispositivoService {
      
    // criando uma lista de dispositivos 
    private final List<Dispositivo> dispositivos;

    // contador de ids
    private static final AtomicLong contador = new AtomicLong();

    public DispositivoService(){
        dispositivos = new ArrayList<>();
        this.cadastrarDispositivo("lampada", "http://localhost:8081/lampada");
        this.cadastrarDispositivo("tv", "http://localhost:8082/tv");
    }

    public Dispositivo cadastrarDispositivo(String tipo, String url){
        Long id = contador.incrementAndGet();
        Dispositivo dispositivo = new  Dispositivo(id, tipo, url);
        dispositivos.add(dispositivo);
        return dispositivo;
    }

    public List<Dispositivo> buscarTodos(){
        return dispositivos;
    }

    public Dispositivo buscarPorId(Long id){
        return this.dispositivos.stream().
                filter(d->d.getId().equals(id))
                .findFirst().orElse(null);
    }
    
}