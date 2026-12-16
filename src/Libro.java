
import java.io.Serializable;

public class Libro extends Material implements Serializable {
    private static final long serialVersionUID = 1L;

    private String autor;
    private boolean disponible;

    public Libro(String codigo, String titulo, int anio, int paginas, String autor, boolean disponible) {
        super(codigo, titulo, anio, paginas);
        this.autor = autor;
        this.disponible = disponible;
    }

    @Override
    public String getTipo() {
        return "Libro";
    }

    public String getAutor() {
        return autor;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}