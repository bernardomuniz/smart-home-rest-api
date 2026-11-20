package engtelecom.std.listarest.controller;

import java.util.ArrayList;

import org.springframework.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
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

    @GetMapping
    public ArrayList<Ambiente> obterTodosAmbientes() {
        return ambienteService.buscarAmbientes();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Ambiente adicionarAmbiente(@RequestBody Ambiente ambiente) {
        return ambienteService.cadastrarAmbiente(ambiente);
    }

    @DeleteMapping("/{nome}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluirAmbiente(@PathVariable("nome") String nome) {
        if (!this.ambienteService.deletarAmbiente(nome)) {
            throw new AmbienteNaoEncontradoException(nome);
        }
    }

    @PostMapping("/{nome}/dispositivos/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public Ambiente adicionarDispositivoAmbiente(@PathVariable("nome") String nome, @PathVariable("id") long id) {
        return ambienteService.adicionarDispositivoAmbiente(nome, id);
    }

    @DeleteMapping("/{nome}/dispositivos/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Ambiente removerDispositivoAmbiente(@PathVariable("nome") String nome, @PathVariable("id") long id) {
        return ambienteService.removerDispositivoAmbiente(nome, id);
    }

}
