package engtelecom.std.listarest.controller;

import engtelecom.std.listarest.service.LampadaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import engtelecom.std.listarest.dto.LampadaDTO;
import engtelecom.std.listarest.entities.Lampada;
import engtelecom.std.listarest.exceptions.BrilhoInvalidoException;


//– Ligar ou desligar; Ajustar o seu brilho 0 a 100;
//– Consultar situação atual (ex: desligado, nível de brilho 50
@RestController
@RequestMapping({"/lampada", "/lampada/"})
public class LampadaController {
    @Autowired
    public LampadaService lampadaService;

    public LampadaDTO lampadaDTO;

    // GET: Buscando a situação da lâmpada
    @GetMapping("/situacao")
    @ResponseStatus(HttpStatus.OK)
    public Lampada obterSituacao(){
        return this.lampadaService.getLampada();
    }
    
    // PUT : ligar a lampada
    @PutMapping("/ligar")
    @ResponseStatus(HttpStatus.OK)
    public void ligarLampada(){
        this.lampadaService.ligarLampada();
    }

    // PUT : desligar a  lampada
    @PutMapping("/desligar")
    @ResponseStatus(HttpStatus.OK)
    public void desligarLampada(){
        this.lampadaService.desligarLampada();
    }

    // PATCH: atualiza o brilho da lâmpada
    @PatchMapping("/{brilho}")
    @ResponseStatus(HttpStatus.OK)
    public void atualizarBrilho(@PathVariable("brilho") int brilho){
        if(this.lampadaService.validaBrilho(brilho)){
            this.lampadaService.atualizarBrilho(brilho);
        }else{
            throw new BrilhoInvalidoException(brilho);
        }

    }
}
