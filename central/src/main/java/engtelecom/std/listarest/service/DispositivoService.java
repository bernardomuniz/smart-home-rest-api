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
    private final HttpClient client;
    private static final JsonMapper jsonMapper = JsonMapper.builder().build();

    // map de operacoes, defininco qual operacao é suportada por cada tipo de dispositivo conectado na central
    private final Map<String, Set<String>> operacoes = Map.of(  
            "lampada", Set.of("estado", "brilho"),
            "tv", Set.of("estado", "canal", "volume"));

    // contador de ids
    private static final AtomicLong contador = new AtomicLong();

    public DispositivoService() {
        dispositivos = new ArrayList<>();
        this.client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
        this.cadastrarDispositivo("lampada", "http://localhost:8081/lampada");
        this.cadastrarDispositivo("tv", "http://localhost:8082/tv");
    }

    public Dispositivo cadastrarDispositivo(String tipo, String url) {
        Long id = contador.incrementAndGet();
        Dispositivo dispositivo = new Dispositivo(id, tipo, url);
        dispositivos.add(dispositivo);
        return dispositivo;
    }

    public List<Dispositivo> buscarTodos() {
        return dispositivos;
    }

    public Dispositivo buscarPorId(Long id) {
        return this.dispositivos.stream().filter(d -> d.getId().equals(id))
                .findFirst().orElse(null);
    }

    public Map<String, Object> consultarDispositivoPorId(long id) {
        Dispositivo dispositivo = buscarPorId(id);

        if (dispositivo == null) {
            throw new DispositivoNaoEncontradoException(id);
        }

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(dispositivo.getUrl()))
                .header("Accept", "application/json")
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                Map<String, Object> estado = jsonMapper.readValue(response.body(),
                        new TypeReference<Map<String, Object>>() {
                        });
                return estado;
            }
        } catch (IOException | InterruptedException e) {
            throw new DispositivoIndisponivelException();
        }
        throw new DispositivoIndisponivelException();
    }

    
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
            throw new DispositivoIndisponivelException();
        }
        return consultarDispositivoPorId(id);
    }

}
