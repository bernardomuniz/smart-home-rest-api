package engtelecom.std.listarest.controller;

import engtelecom.std.listarest.service.LampadaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/lampada", "/lampada/"})
public class LampadaController {
    @Autowired
    private LampadaService lampadaService;

    @GetMapping("/{situacao}")
    @ResponseStatus(HttpStatus.OK)
    public Lampada obterSituacao

}
