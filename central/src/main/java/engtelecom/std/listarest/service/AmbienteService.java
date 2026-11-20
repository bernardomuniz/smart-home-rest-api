package engtelecom.std.listarest.service;

import java.net.http.HttpClient;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Component;

import engtelecom.std.listarest.entities.Ambiente;
import engtelecom.std.listarest.entities.Dispositivo;
import engtelecom.std.listarest.exceptions.AmbienteDuplicadoException;
import tools.jackson.databind.json.JsonMapper;

@Component
public class AmbienteService {
    // lista de todos os ambientes criados na api central
    private List<Ambiente> ambientes;
    // hash de ambientes e um set com os dispositivos associados a esse ambiente
    private final Map<Ambiente, Set<Dispositivo>> ambientesPorDispositivo;

    private final HttpClient client;
    private static final JsonMapper jsonMapper = JsonMapper.builder().build();

    public AmbienteService() {
        this.ambientes = new ArrayList<>();
        this.ambientesPorDispositivo = new HashMap<>();
        this.client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
    }

    public Ambiente cadastrarAmbiente(Ambiente ambiente) {

        for (Ambiente a : ambientes) {
            if (a.getNome().equals(ambiente.getNome())) {
                throw new AmbienteDuplicadoException(ambiente.getNome());
            }
        }

        ambientes.add(ambiente);
        return ambiente;
    }

    public boolean deletarAmbiente(String nome) {
        if (this.ambientes.removeIf(a -> a.getNome().equals(nome))) {
            Ambiente ambienteEncontrado = null;
            for (Ambiente a : ambientesPorDispositivo.keySet()) {
                if (a.getNome().equals(nome)) {
                    ambienteEncontrado = a;
                    break;
                }
            }
            ambientesPorDispositivo.remove(ambienteEncontrado);
            return true;
        }
        return false;
    }

    public List<Ambiente> buscarAmbientes(){
       return ambientes;
    }
}
