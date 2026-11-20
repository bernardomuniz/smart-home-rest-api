package engtelecom.std.listarest.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import engtelecom.std.listarest.entities.Dispositivo;
import engtelecom.std.listarest.service.DispositivoService;

@RestController
@RequestMapping({ "/dispositivos", "/dispositivos/" })
public class DispositivoController {

    @Autowired
    private DispositivoService dispositivoService;

    // Lista todos os dispositivos conectados na central 
    @GetMapping
    public List<Dispositivo> obterTodosDispositivos() {
        return dispositivoService.buscarTodos();
    }

    // Encaminha um get para o dispositivo com base no ID e retorna o estado dele
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Map<String,Object> obterDispositivo(@PathVariable("id") long id) {
        return dispositivoService.consultarDispositivoPorId(id);
    }

    // Controla individualmente um dispositivo
    @PatchMapping ("/{id}/{operacao}")
    @ResponseStatus(HttpStatus.OK)
    public Map<String, Object> controlarDispositivo(@PathVariable("id") long id, @PathVariable("operacao") String operacao, @RequestBody Map<String,Object> comando){
        return dispositivoService.controlarDispositivo(id, operacao, comando);
    }

}