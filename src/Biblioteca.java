public class Biblioteca {
    public static final int CAPACIDAD_MAXIMA = 50;

    private Material[] materiales;
    private int cantidad;

    public Biblioteca() {
        this.materiales = new Material[CAPACIDAD_MAXIMA];
        this.cantidad = 0;
    }

    public int getCantidad() {
        return cantidad;
    }

    public Material[] getMateriales() {
        return materiales;
    }

    public boolean registrarMaterial(Material material) {
        if (material == null) {
            return false;
        }
        if (cantidad >= CAPACIDAD_MAXIMA) {
            return false;
        }
        if (buscarPorCodigo(material.getCodigo()) != null) {
            return false;
        }
        materiales[cantidad] = material;
        cantidad++;
        return true;
    }

    public Material buscarPorCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            return null;
        }
        String buscado = codigo.trim();
        for (int i = 0; i < cantidad; i++) {
            if (materiales[i].getCodigo().equalsIgnoreCase(buscado)) {
                return materiales[i];
            }
        }
        return null;
    }

    private int buscarIndicePorCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            return -1;
        }
        String buscado = codigo.trim();
        for (int i = 0; i < cantidad; i++) {
            if (materiales[i].getCodigo().equalsIgnoreCase(buscado)) {
                return i;
            }
        }
        return -1;
    }

    public void listarMateriales() {
        if (cantidad == 0) {
            System.out.println("No hay materiales registrados en la biblioteca.");
            return;
        }
        System.out.printf("=== Listado de materiales (%d/%d) ===%n", cantidad, CAPACIDAD_MAXIMA);
        for (int i = 0; i < cantidad; i++) {
            System.out.printf("%d. %s%n", i + 1, materiales[i].ficha());
        }
    }

    public boolean actualizarMaterial(String codigo, String nuevoTitulo, int nuevoAnio) {
        Material encontrado = buscarPorCodigo(codigo);
        if (encontrado == null) {
            return false;
        }
        encontrado.setTitulo(nuevoTitulo);
        encontrado.setAnio(nuevoAnio);
        return true;
    }

    public boolean eliminarPorCodigo(String codigo) {
        int indice = buscarIndicePorCodigo(codigo);
        if (indice == -1) {
            return false;
        }
        for (int i = indice; i < cantidad - 1; i++) {
            materiales[i] = materiales[i + 1];
        }
        materiales[cantidad - 1] = null;
        cantidad--;
        return true;
    }

    public String prestarMaterial(String codigo) {
        Material encontrado = buscarPorCodigo(codigo);
        if (encontrado == null) {
            return "No se encontro ningun material con ese codigo.";
        }
        if (!(encontrado instanceof Prestable)) {
            return "La revista no es prestable.";
        }
        Prestable prestable = (Prestable) encontrado;
        if (prestable.prestar()) {
            return "Prestamo registrado correctamente.";
        }
        return "El libro ya se encuentra prestado.";
    }

    public String devolverMaterial(String codigo) {
        Material encontrado = buscarPorCodigo(codigo);
        if (encontrado == null) {
            return "No se encontro ningun material con ese codigo.";
        }
        if (!(encontrado instanceof Prestable)) {
            return "La revista no es prestable.";
        }
        Prestable prestable = (Prestable) encontrado;
        if (prestable.devolver()) {
            return "Devolucion registrada correctamente.";
        }
        return "El libro ya estaba disponible.";
    }
}