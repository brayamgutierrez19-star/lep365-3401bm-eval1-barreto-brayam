
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Material> materiales;

    public Biblioteca() {
        this.materiales = new ArrayList<>();
    }

    public void agregarMaterial(Material material) {
        materiales.add(material);
    }

    public List<Material> getMateriales() {
        return materiales;
    }

    public void cargarDesdeCSV(String rutaArchivo) {
        File archivo = new File(rutaArchivo);
        if (!archivo.exists()) {
            System.out.println("No se encontro el archivo CSV: " + rutaArchivo);
            return;
        }

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(archivo), StandardCharsets.UTF_8))) {

            String linea;
            boolean primeraLinea = true;

            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty()) {
                    continue;
                }

                if (primeraLinea && linea.toLowerCase().startsWith("codigo")) {
                    primeraLinea = false;
                    continue;
                }
                primeraLinea = false;

                String[] partes = linea.split("[,;]", -1);
                if (partes.length < 7) {
                    System.out.println("Linea invalida omitida: " + linea);
                    continue;
                }

                String codigo = partes[0].trim();
                String tipo = partes[1].trim();
                String titulo = partes[2].trim();
                int anio = Integer.parseInt(partes[3].trim());
                int paginas = Integer.parseInt(partes[4].trim());
                String col6 = partes[5].trim();
                String col7 = partes[6].trim();

                if (tipo.equalsIgnoreCase("Libro")) {
                    boolean disponible = Boolean.parseBoolean(col7)
                            || col7.equalsIgnoreCase("true")
                            || col7.equalsIgnoreCase("si")
                            || col7.equalsIgnoreCase("sí")
                            || col7.equals("1");
                    agregarMaterial(new Libro(codigo, titulo, anio, paginas, col6, disponible));
                } else if (tipo.equalsIgnoreCase("Revista")) {
                    int numero = Integer.parseInt(col6);
                    agregarMaterial(new Revista(codigo, titulo, anio, paginas, numero, col7));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error al leer el CSV: " + e.getMessage());
        }
    }
    public void guardarEnBinario(String rutaArchivo) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(rutaArchivo))) {
            oos.writeObject(materiales);
        } catch (IOException e) {
            System.out.println("Error al guardar en binario: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void cargarDesdeBinario(String rutaArchivo) {
        File archivo = new File(rutaArchivo);
        if (!archivo.exists()) {
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            this.materiales = (List<Material>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar desde binario: " + e.getMessage());
        }
    }
}