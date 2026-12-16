
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        // Carga automática desde CSV al iniciar
        biblioteca.cargarDesdeCSV("datos/biblioteca.csv");

        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("\n--- MENÚ BIBLIOTECA ---");
            System.out.println("1. Listar materiales");
            System.out.println("2. Guardar en binario");
            System.out.println("3. Cargar desde binario");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opción: ");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer

                switch (opcion) {
                    case 1:
                        System.out.println("\nMateriales actuales:");
                        biblioteca.getMateriales().forEach(m ->
                                System.out.println("- [" + m.getTipo() + "] " + m.getCodigo() + ": " + m.getTitulo()));
                        break;
                    case 2:
                        biblioteca.guardarEnBinario("datos/biblioteca.dat");
                        System.out.println("Datos guardados en binario.");
                        break;
                    case 3:
                        biblioteca.cargarDesdeBinario("datos/biblioteca.dat");
                        System.out.println("Datos cargados desde binario.");
                        break;
                    case 4:
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } else {
                scanner.nextLine(); // Limpiar entrada inválida
            }

        } while (opcion != 4);

        scanner.close();
    }
}