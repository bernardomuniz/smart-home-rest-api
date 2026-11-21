package engtelecom.std.listarest.controller;

import java.util.ArrayList;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import engtelecom.std.listarest.entities.Ambiente;
import engtelecom.std.listarest.exceptions.AmbienteNaoEncontradoException;
import engtelecom.std.listarest.service.AmbienteService;

@RestController
@RequestMapping({ "/ambientes", "/ambientes/" })
public class AmbienteController {
    @Autowired
    private AmbienteService ambienteService;

    // listando todos os ambientes criados na central
    @GetMapping
    public ArrayList<Ambiente> obterTodosAmbientes() {
        return ambienteService.buscarAmbientes();
    }

    // adicionando um ambiente
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Ambiente adicionarAmbiente(@RequestBody Ambiente ambiente) {
        return ambienteService.cadastrarAmbiente(ambiente);
    }

    // deletando um ambiente
    @DeleteMapping("/{nome}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluirAmbiente(@PathVariable("nome") String nome) {
        if (!this.ambienteService.deletarAmbiente(nome)) {
            throw new AmbienteNaoEncontradoException(nome);
        }
    }

    // adicionando um ambiente
    @PostMapping("/{nome}/dispositivos/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public Ambiente adicionarDispositivoAmbiente(@PathVariable("nome") String nome, @PathVariable("id") long id) {
        return ambienteService.adicionarDispositivoAmbiente(nome, id);
    }

    // removendo um ambiente
    @DeleteMapping("/{nome}/dispositivos/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Ambiente removerDispositivoAmbiente(@PathVariable("nome") String nome, @PathVariable("id") long id) {
        return ambienteService.removerDispositivoAmbiente(nome, id);
    }

    // ligando/desligando todos os dispositivos de um ambiente
    @PatchMapping ("/{nome}/estado")
    @ResponseStatus(HttpStatus.OK)
    public Map<Long, Map<String, Object>> alterarEstadoAmbiente(@PathVariable("nome") String nome, @RequestBody Map<String,Object> comando){
        return ambienteService.alterarEstadoAmbiente(nome, comando);
    }
}
