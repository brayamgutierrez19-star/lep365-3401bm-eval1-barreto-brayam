public class Revista extends Material {
    private int numero;
    private String periodicidad;

    public Revista(String codigo, String titulo, int anio, int numero, String periodicidad) {
        super(codigo, titulo, anio);
        setNumero(numero);
        setPeriodicidad(periodicidad);
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        if (numero <= 0) {
            throw new IllegalArgumentException("El numero debe ser mayor que cero.");
        }
        this.numero = numero;
    }

    public String getPeriodicidad() {
        return periodicidad;
    }

    public void setPeriodicidad(String periodicidad) {
        if (periodicidad == null || periodicidad.trim().isEmpty()) {
            throw new IllegalArgumentException("La periodicidad no puede estar vacia.");
        }
        this.periodicidad = periodicidad.trim();
    }

    @Override
    public String tipo() {
        return "Revista";
    }

    @Override
    public String ficha() {
        return String.format(
                "[%s] Codigo: %s | Titulo: %s | Anio: %d | Numero: %d | Periodicidad: %s | Estado: No prestable",
                tipo(),
                getCodigo(),
                getTitulo(),
                getAnio(),
                numero,
                periodicidad
        );
    }
}