package engtelecom.std.listarest.controller;

import engtelecom.std.listarest.service.LampadaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;


//– Ligar ou desligar; Ajustar o seu brilho 0 a 100;
//– Consultar situação atual (ex: desligado, nível de brilho 50
@RestController
@RequestMapping({"/lampada", "/lampada/"})
public class LampadaController {
    @Autowired
    public LampadaService lampadaService;
    Lampada lampada = lampadaService.getLampada();
    
    // GET: Buscando a situação da lâmpada
    @GetMapping("/{situacao}")
    @ResponseStatus(HttpStatus.OK)
    public Lampada obterSituacao(){
        this.lampadaService.verEstado();
        return lampada;
    }
    
    // PATCH : atualiza o estado da lampada (ligado ou desligado)
    @PutMapping("/{estado}")
    @ResponseStatus(HttpStatus.OK)
    public Lampada atualizarEstado(@PathVariable boolean estado){
        this.lampadaService.atualizarEstado(estado);
        return lampada;
    }

    // PATCH: atualiza o brilho da lâmpada
    @PatchMapping("/{brilho}")
    @ResponseStatus(HttpStatus.OK)
    public Lampada atualizarBrilho(@PathVariable int brilho){
        this.atualizarBrilho(brilho);
        return lampada;
    }
}
