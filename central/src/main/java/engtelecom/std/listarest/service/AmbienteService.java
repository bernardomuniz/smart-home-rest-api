package engtelecom.std.listarest.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import engtelecom.std.listarest.entities.Ambiente;
import engtelecom.std.listarest.exceptions.AmbienteDuplicadoException;
import engtelecom.std.listarest.exceptions.AmbienteNaoEncontradoException;
import engtelecom.std.listarest.exceptions.DispositivoNaoEncontradoException;

@Component
public class AmbienteService {
    // hash dos nomes dos ambientes como chave e o ambiente com os atributos associado a ele (dispositivo e nome)
    private final Map<String, Ambiente> ambientes;

    @Autowired
    private DispositivoService dispositivoService;


    public AmbienteService() {
        this.ambientes = new HashMap<>();
    }


    public Ambiente cadastrarAmbiente(Ambiente ambiente) {

        if (ambientes.containsKey(ambiente.getNome())) {
            throw new AmbienteDuplicadoException(ambiente.getNome());
        }

        ambientes.put(ambiente.getNome(), ambiente);
        return ambiente;
    }

    // deletar o nome de um ambiente
    public boolean deletarAmbiente(String nome) {
        if (ambientes.remove(nome) == null) {
            return false;
        }
        return true;
    }

    // retorna uma lsita com os nomes dos dispositivos associados ao ambiente
    public ArrayList<Ambiente> buscarAmbientes() {
        return new ArrayList<>(ambientes.values());
    }

    // adicionar dispositivo em um ambiente
    public Ambiente adicionarDispositivoAmbiente(String nome, Long id) {
        Ambiente ambiente = ambientes.get(nome); // busca o ambiente pelo nome

        if (ambiente == null) {
            throw new AmbienteNaoEncontradoException(nome); // verifica se o ambiente existe
        }

        if (dispositivoService.buscarPorId(id) == null) {
            throw new DispositivoNaoEncontradoException(id);  // verifica se o dispositivo existe
        }

        // faz a adição do id do dispositivo na lista desse ambiente 
        ambiente.getDispositivos().add(id);
        return ambiente;
    }

    // remover o dispositivo de um ambiente
    public Ambiente removerDispositivoAmbiente(String nome, Long id) {
        Ambiente ambiente = ambientes.get(nome);

        if (ambiente == null) {
            throw new AmbienteNaoEncontradoException(nome);
        }

        if (dispositivoService.buscarPorId(id) == null) {
            throw new DispositivoNaoEncontradoException(id);
        }

        // remover o id do dispositivo na lista desse ambiente
        ambiente.getDispositivos().remove(id);
        return ambiente;
    }

    // ligar/desligar todos os dispositivos de um ambiente
    public Map<Long, Map<String, Object>> alterarEstadoAmbiente(String nome, Map<String, Object> comando) {
        Ambiente ambiente = ambientes.get(nome);
        if (ambiente == null) {
            throw new AmbienteNaoEncontradoException(nome);
        }

        Set<Long> dispositivos = ambiente.getDispositivos();

        for (Long id : dispositivos) {
            // Só realiza a alteração no ambiente se todos os dispositivos estiverem ativos
            dispositivoService.consultarDispositivoPorId(id);
        }

        // mapa para guardar o etado de cada dispositivo
        Map<Long, Map<String, Object>> resultado = new HashMap<>();

        // laço para ligar/desligar todos os dispostivos do ambiente
        for (Long id : dispositivos) {
            Map<String, Object> estado = dispositivoService.controlarDispositivo(id, "estado", comando);
            resultado.put(id, estado);
        }

        return resultado; 
    }
}
