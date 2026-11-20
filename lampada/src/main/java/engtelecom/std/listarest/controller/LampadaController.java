package engtelecom.std.listarest.controller;

import engtelecom.std.listarest.service.LampadaService;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import engtelecom.std.listarest.dto.LampadaBrilhoDTO;
import engtelecom.std.listarest.dto.LampadaLigadaDTO;
import engtelecom.std.listarest.entities.Lampada;
import engtelecom.std.listarest.exceptions.BrilhoInvalidoException;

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
    
    // PATCH: alterando brilho da lampada
    @PatchMapping("/brilho")
    @ResponseStatus(HttpStatus.OK)
    public void atualizarBrilho(@Valid @RequestBody LampadaBrilhoDTO dto){
            if (!lampadaService.validaBrilho(dto.brilho())) {
                throw new BrilhoInvalidoException(dto.brilho());
            }else{
                lampadaService.atualizarBrilho(dto.brilho());
            }
        
    }

    // PATCH: alterando estado da lampada
    @PatchMapping("/estado")
    @ResponseStatus(HttpStatus.OK)
    public void atualizarEstado(@Valid @RequestBody LampadaLigadaDTO dto){
            lampadaService.alterarEstado(dto.ligada());
       
    }

}
