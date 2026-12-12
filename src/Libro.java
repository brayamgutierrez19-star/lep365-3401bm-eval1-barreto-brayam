public class Libro extends Material implements Prestable {
    private String autor;
    private int paginas;
    private boolean disponible;

    public Libro(String codigo, String titulo, int anio, String autor, int paginas) {
        super(codigo, titulo, anio);
        setAutor(autor);
        setPaginas(paginas);
        this.disponible = true;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("El autor no puede estar vacio.");
        }
        this.autor = autor.trim();
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        if (paginas <= 0) {
            throw new IllegalArgumentException("Las paginas deben ser mayores que cero.");
        }
        this.paginas = paginas;
    }

    @Override
    public boolean prestar() {
        if (!disponible) {
            return false;
        }
        disponible = false;
        return true;
    }

    @Override
    public boolean devolver() {
        if (disponible) {
            return false;
        }
        disponible = true;
        return true;
    }

    @Override
    public boolean estaDisponible() {
        return disponible;
    }

    @Override
    public String tipo() {
        return "Libro";
    }

    @Override
    public String ficha() {
        String estado = disponible ? "Disponible" : "Prestado";
        return String.format(
                "[%s] Codigo: %s | Titulo: %s | Anio: %d | Autor: %s | Paginas: %d | Estado: %s",
                tipo(),
                getCodigo(),
                getTitulo(),
                getAnio(),
                autor,
                paginas,
                estado
        );
    }
}