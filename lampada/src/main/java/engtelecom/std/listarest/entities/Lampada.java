package engtelecom.std.listarest.entities;

public class Lampada {
    private int brilho;
    private boolean ligada;

    public Lampada(int brilho, boolean ligada) {
        this.brilho = brilho;
        this.ligada = ligada;
    }

    public int getBrilho() {
        return brilho;
    }

    public void setBrilho(int brilho) {
        this.brilho = brilho;
    }

    public boolean isLigada() {
        return ligada;
    }

    public void setLigada(boolean ligada) {
        this.ligada = ligada;
    }


}
