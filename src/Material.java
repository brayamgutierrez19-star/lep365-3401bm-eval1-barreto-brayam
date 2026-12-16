import java.io.Serializable;

public abstract class Material implements Serializable {
    private static final long serialVersionUID = 1L;

    protected String codigo;
    protected String titulo;
    protected int anio;
    protected int paginas;

    public Material(String codigo, String titulo, int anio, int paginas) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.anio = anio;
        this.paginas = paginas;
    }

    public abstract String getTipo();

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnio() {
        return anio;
    }

    public int getPaginas() {
        return paginas;
    }
}