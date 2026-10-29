package engtelecom.std.listarest.entities;

public class Lampada {
    private int brilho;
    private boolean estado;

    public Lampada(int brilho, boolean estado) {
        this.brilho = brilho;
        this.estado = estado;
    }

    public boolean getEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public int getBrilho() {
        return brilho;
    }

    public void setBrilho(int brilho) {
        this.brilho = brilho;
    }

    public void add(Lampada lampada) {
    }
}
