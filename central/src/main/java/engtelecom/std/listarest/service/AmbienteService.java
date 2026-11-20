package engtelecom.std.listarest.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Component;

import engtelecom.std.listarest.entities.Ambiente;
import engtelecom.std.listarest.exceptions.AmbienteDuplicadoException;
import engtelecom.std.listarest.exceptions.AmbienteNaoEncontradoException;
import engtelecom.std.listarest.exceptions.DispositivoNaoEncontradoException;

@Component
public class AmbienteService {
    // hash de ambientes e um set com os dispositivos associados a esse ambiente
    private final Map<String, Ambiente> ambientes;

    private final DispositivoService dispositivoService;

    public AmbienteService() {
        this.ambientes = new HashMap<>();
        this.dispositivoService = new DispositivoService();
    }

    public Ambiente cadastrarAmbiente(Ambiente ambiente) {

        if (ambientes.containsKey(ambiente.getNome())) {
            throw new AmbienteDuplicadoException(ambiente.getNome());
        }

        ambientes.put(ambiente.getNome(), ambiente);
        return ambiente;
    }

    public boolean deletarAmbiente(String nome) {
        if(ambientes.remove(nome) == null){
            return false;
        }
        return true;
    }

    public ArrayList<Ambiente> buscarAmbientes(){
       return new ArrayList<>(ambientes.values());
    }

    public Ambiente adicionarDispositivoAmbiente(String nome, Long id){
        Ambiente ambiente = ambientes.get(nome);
        
        if (ambiente == null) {
            throw new AmbienteNaoEncontradoException(nome);
        }

        if (dispositivoService.buscarPorId(id) == null) {
            throw new DispositivoNaoEncontradoException(id);
        }

        ambiente.getDispositivos().add(id);
        return ambiente;
    }

    public Ambiente removerDispositivoAmbiente(String nome, Long id){
        Ambiente ambiente = ambientes.get(nome);
        
        if (ambiente == null) {
            throw new AmbienteNaoEncontradoException(nome);
        }

        if (dispositivoService.buscarPorId(id) == null) {
            throw new DispositivoNaoEncontradoException(id);
        }

        ambiente.getDispositivos().remove(id);
        return ambiente;
    }
}
