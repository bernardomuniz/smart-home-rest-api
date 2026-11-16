package engtelecom.std.listarest.dto;

public class LampadaDTO {
    private int brilho;
    private boolean ligada;

    public int getBrilho() {
        return brilho;
    }

    public void setBrilho(int brilho) {
        this.brilho = brilho;
    }

    public boolean isEstado() {
        return ligada;
    }

    public void setEstado(boolean ligada) {
        this.ligada = ligada;
    }
    
}
