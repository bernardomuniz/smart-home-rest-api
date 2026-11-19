package engtelecom.std.listarest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import engtelecom.std.listarest.entities.Dispositivo;
import engtelecom.std.listarest.exceptions.DispositivoNaoEncontradoException;
import engtelecom.std.listarest.service.DispositivoService;

@RestController
@RequestMapping({ "/dispositivos", "/dispositivos/" })
public class DispositivoController {

    @Autowired
    private DispositivoService dispositivoService;

    @GetMapping
    public List<Dispositivo> obterTodosDispositivos() {
        return dispositivoService.buscarTodos();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Dispositivo obterDispositivo(@PathVariable("id") long id) {
        Dispositivo d = this.dispositivoService.buscarPorId(id);
        if (d != null) {
            return d;
        }
        throw new DispositivoNaoEncontradoException(id);
    }

}