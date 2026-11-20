package engtelecom.std.listarest.entities;

import java.util.ArrayList;
import java.util.List;

public class Ambiente {
    private String nome;

    public Ambiente(){
        
    }
    
    public Ambiente(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
}
