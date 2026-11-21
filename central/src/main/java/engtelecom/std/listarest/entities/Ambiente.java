package engtelecom.std.listarest.entities;

import java.util.HashSet;

import java.util.Set;


public class Ambiente {
    private String nome;
    // um ambiente possui um set com todos ids dos dispositivos associados a ele
    private Set<Long> dispositivos = new HashSet<>();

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

    public Set<Long> getDispositivos(){
        return dispositivos;
    }
    
}
