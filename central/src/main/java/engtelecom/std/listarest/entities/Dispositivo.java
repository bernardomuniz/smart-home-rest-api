package engtelecom.std.listarest.entities;

public class Dispositivo {
    private Long id;
    private String url;
    private String tipo;

    public Dispositivo(Long id, String tipo, String url) {
        this.id = id;
        this.tipo = tipo;
        this.url = url;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getUrl() {
        return url;
    }
    public void setUrl(String url) {
        this.url = url;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }



}
