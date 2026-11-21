package engtelecom.std.listarest.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.time.Duration;
import org.springframework.stereotype.Component;

import engtelecom.std.listarest.entities.Dispositivo;
import engtelecom.std.listarest.exceptions.ComandoRecusadoException;
import engtelecom.std.listarest.exceptions.DispositivoIndisponivelException;
import engtelecom.std.listarest.exceptions.DispositivoNaoEncontradoException;
import engtelecom.std.listarest.exceptions.OperacaoNaoSuportadaException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

@Component
public class DispositivoService {

    // lista de todos os dispositivos conectados na api central
    private final List<Dispositivo> dispositivos;

    // map de operacoes, definindo qual operacao é suportada por cada tipo de
    // dispositivo conectado na central
    private final Map<String, Set<String>> operacoes = Map.of(
            "lampada", Set.of("estado", "brilho"),
            "tv", Set.of("estado", "canal", "volume"));

    // contador de ids
    private final AtomicLong contador = new AtomicLong();

    private final HttpClient client;
    private static final JsonMapper jsonMapper = JsonMapper.builder().build();

    public DispositivoService() {
        dispositivos = new ArrayList<>();
        this.client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
        this.cadastrarDispositivo("lampada", "http://localhost:8081/lampada");
        this.cadastrarDispositivo("tv", "http://localhost:8082/tv");
    }

    // cadastra os dispositivos com base no tipo e na url
    public Dispositivo cadastrarDispositivo(String tipo, String url) {
        Long id = contador.incrementAndGet();
        Dispositivo dispositivo = new Dispositivo(id, tipo, url);
        dispositivos.add(dispositivo);
        return dispositivo;
    }

    // returna a lista de todos os dispositivos conectados na central
    public List<Dispositivo> buscarTodos() {
        return dispositivos;
    }

    // busca um dispositivo conectado na central pelo id
    public Dispositivo buscarPorId(Long id) {
        return this.dispositivos.stream().filter(d -> d.getId().equals(id))
                .findFirst().orElse(null);
    }

    // retorna um json com o estado atual dos atributos de cada dispositivo:
    // ex: localhost:8080/dispositivos/1 -> retorno: {"brilho":100,"ligada":true}
    public Map<String, Object> consultarDispositivoPorId(long id) {
        Dispositivo dispositivo = buscarPorId(id); // busca o dispositivo pelo id

        if (dispositivo == null) {
            throw new DispositivoNaoEncontradoException(id); // lança uma exceção se não encontrar
        }

        String url = dispositivo.getUrl(); // pega a url do dispositivo para realizar a requisição http
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                //mapa de string (chave: ligada, brilho, volume e etc) e object(valor: boolean, int e etc) para guardar o retorno da requisição 
                Map<String, Object> estado = jsonMapper.readValue(response.body(), 
                        new TypeReference<Map<String, Object>>() {
                        });
                return estado; // retorna o estado do objeto
            }
        } catch (IOException | InterruptedException e) {
            throw new DispositivoIndisponivelException(); // se não conseguiu fazer a requisição, retorna uma exceção
        }
        throw new DispositivoIndisponivelException();
    }


    // controlar individualmente um dispositivo
    public Map<String, Object> controlarDispositivo(Long id, String operacao, Map<String, Object> comando) {
        Dispositivo dispositivo = buscarPorId(id);

        if (dispositivo == null) {
            throw new DispositivoNaoEncontradoException(id);
        }

        String url = dispositivo.getUrl();
        String jsonBody = jsonMapper.writeValueAsString(comando); 

        Set<String> operacoesDispostivo = operacoes.get(dispositivo.getTipo());

        if (!operacoesDispostivo.contains(operacao)) {
            throw new OperacaoNaoSuportadaException(operacao, dispositivo.getTipo());
        }

        // requisição http realizando um patch no dispositivo
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url + "/" + operacao))
                .header("Content-Type", "application/json")
                .method("PATCH", HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            switch (response.statusCode()) {
                case 200 -> {
                }
                case 400, 422 -> throw new ComandoRecusadoException(response.body());
                default -> throw new DispositivoIndisponivelException();
            }
        } catch (IOException | InterruptedException e) {
            throw new DispositivoIndisponivelException(); // se não conseguiu fazer a requisição, retorna uma exceção
        }
        return consultarDispositivoPorId(id); // consulta o estado novo do dispositivo depois de fazer a alteração
    }

}
