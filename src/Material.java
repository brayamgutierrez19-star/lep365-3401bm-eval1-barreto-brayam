public abstract class Material {
    private String codigo;
    private String titulo;
    private int anio;

    public Material(String codigo, String titulo, int anio) {
        setCodigo(codigo);
        setTitulo(titulo);
        setAnio(anio);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El codigo no puede estar vacio.");
        }
        this.codigo = codigo.trim();
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El titulo no puede estar vacio.");
        }
        this.titulo = titulo.trim();
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        if (anio <= 0) {
            throw new IllegalArgumentException("El anio debe ser mayor que cero.");
        }
        this.anio = anio;
    }

    public abstract String tipo();

    public abstract String ficha();
}