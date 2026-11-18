package engtelecom.std.listarest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import engtelecom.std.listarest.dto.TVDTO;
import engtelecom.std.listarest.entities.TV;
import engtelecom.std.listarest.exceptions.CanalInvalidoException;
import engtelecom.std.listarest.exceptions.VolumeInvalidoException;
import engtelecom.std.listarest.service.TVService;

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
    
      // PATCH: alterando parâmetros da TV
    @PatchMapping 
    @ResponseStatus (HttpStatus.OK)
    public void atualizarTV(@RequestBody TVDTO dto){
        if (dto.volume() != null) {
            if (!tvService.validaVolume(dto.volume())) {
                throw new VolumeInvalidoException(dto.volume());
            }
        } 
        
        if (dto.canal() != null) {
            if (!tvService.validaCanal(dto.canal())) {
                throw new CanalInvalidoException(dto.canal());
            }
        } 
        
        if (dto.ligada() != null) {
            tvService.alterarEstado(dto.ligada());
        }if (dto.canal() != null) {
            tvService.alterarCanal(dto.canal());
        }if (dto.volume() != null ) {
            tvService.alterarVolume(dto.volume());
        }

    }

}
