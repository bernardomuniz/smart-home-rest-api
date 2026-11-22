package engtelecom.std.listarest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import engtelecom.std.listarest.dto.TVCanalDTO;
import engtelecom.std.listarest.dto.TVLigadaDTO;
import engtelecom.std.listarest.dto.TVVolumeDTO;
import engtelecom.std.listarest.entities.TV;
import engtelecom.std.listarest.exceptions.CanalInvalidoException;
import engtelecom.std.listarest.exceptions.VolumeInvalidoException;
import engtelecom.std.listarest.service.TVService;
import jakarta.validation.Valid;

@RestController
@RequestMapping({"/tv", "/tv/"})
public class TVController {
    @Autowired 
    private TVService tvService;
    
    // GET: Buscando a situação da TV
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public TV obterSituacao(){
        return this.tvService.getTV();
    }
    
    // PATCH: alterando estado da TV
    @PatchMapping("/estado")
    @ResponseStatus (HttpStatus.OK)
    public TV atualizarEstado(@Valid @RequestBody TVLigadaDTO dto){
        return tvService.alterarEstado(dto.ligada());
    }

    // PATCH: alterando canal da TV
    @PatchMapping("/canal")
    @ResponseStatus (HttpStatus.OK)
    public TV atualizarCanal(@Valid @RequestBody TVCanalDTO dto){
        if(!tvService.validaCanal(dto.canal())){
           throw new CanalInvalidoException(dto.canal());
        }else{
           return tvService.alterarCanal(dto.canal());
        }
    }


    // PATCH: alterando volume da TV
    @PatchMapping("/volume")
    @ResponseStatus (HttpStatus.OK)
    public TV atualizarVolume(@Valid @RequestBody TVVolumeDTO dto){
        if(!tvService.validaVolume(dto.volume())){
           throw new VolumeInvalidoException(dto.volume());
        }else{
            return tvService.alterarVolume(dto.volume());
        }
    }

}
