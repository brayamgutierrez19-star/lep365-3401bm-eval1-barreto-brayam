
import java.io.Serializable;

public class Revista extends Material implements Serializable {
    private static final long serialVersionUID = 1L;

    private int numero;
    private String periodicidad;

    public Revista(String codigo, String titulo, int anio, int paginas, int numero, String periodicidad) {
        super(codigo, titulo, anio, paginas);
        this.numero = numero;
        this.periodicidad = periodicidad;
    }

    @Override
    public String getTipo() {
        return "Revista";
    }

    public int getNumero() {
        return numero;
    }

    public String getPeriodicidad() {
        return periodicidad;
    }
}