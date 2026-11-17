package engtelecom.std.listarest.controller;

import engtelecom.std.listarest.service.LampadaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import engtelecom.std.listarest.dto.LampadaDTO;
import engtelecom.std.listarest.entities.Lampada;
import engtelecom.std.listarest.exceptions.BrilhoInvalidoException;
import jakarta.validation.Valid;


//– Ligar ou desligar; Ajustar o seu brilho 0 a 100;
//– Consultar situação atual (ex: desligado, nível de brilho 50
@RestController
@RequestMapping({"/lampada", "/lampada/"})
public class LampadaController {
    @Autowired
    private LampadaService lampadaService;

    // GET: Buscando a situação da lâmpada
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Lampada obterSituacao(){
        return this.lampadaService.getLampada();
    }
    
    // PATCH : ligar e desligar a lampada
    @PatchMapping("/estado/{estado}")
    @ResponseStatus(HttpStatus.OK)
    public void atualizarEstado(@PathVariable boolean estado, @Valid @RequestBody LampadaDTO dto){
        lampadaService.alterarEstado(estado);
    }


    // PATCH: atualiza o brilho da lâmpada
    @PatchMapping("/brilho/{brilho}")
    @ResponseStatus(HttpStatus.OK)
    public void atualizarBrilho(@PathVariable("brilho") int brilho, @Valid @RequestBody LampadaDTO dto){
        if(this.lampadaService.validaBrilho(brilho)){
            this.lampadaService.atualizarBrilho(dto.brilho());
        }else{
            throw new BrilhoInvalidoException(brilho);
        }

    }
}
