import java.time.*;

public class PaginaWeb {

    private String url;
    private String titulo;
    private LocalDate fechaAcceso;
    
    public PaginaWeb() {
    }

    public PaginaWeb(String url, String titulo) {
        this.url = url;
        this.titulo = titulo;
        this.fechaAcceso = LocalDate.now();
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public LocalDate getFechaAcceso() {
        return fechaAcceso;
    }

    public void setFechaAcceso(LocalDate fechaAcceso) {
        this.fechaAcceso = fechaAcceso;
    }

    @Override
    public String toString() {
        return url + " - " + titulo + " - " + fechaAcceso;
    }

    

}