import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero(scanner, "Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    registrarMaterialMenu(scanner, biblioteca);
                    break;
                case 2:
                    biblioteca.listarMateriales();
                    break;
                case 3:
                    buscarMaterialMenu(scanner, biblioteca);
                    break;
                case 4:
                    actualizarMaterialMenu(scanner, biblioteca);
                    break;
                case 5:
                    eliminarMaterialMenu(scanner, biblioteca);
                    break;
                case 6:
                    prestarMaterialMenu(scanner, biblioteca);
                    break;
                case 7:
                    devolverMaterialMenu(scanner, biblioteca);
                    break;
                case 0:
                    System.out.println("Saliendo del sistema. Hasta luego.");
                    break;
                default:
                    System.out.println("Opcion invalida. Intente nuevamente.");
                    break;
            }
            System.out.println();
        } while (opcion != 0);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("==== BIBLIOTECA LEP365 ====");
        System.out.println("1. Registrar material");
        System.out.println("2. Listar materiales");
        System.out.println("3. Buscar por código");
        System.out.println("4. Actualizar material");
        System.out.println("5. Eliminar material");
        System.out.println("6. Prestar material");
        System.out.println("7. Devolver material");
        System.out.println("0. Salir");
    }

    private static void registrarMaterialMenu(Scanner scanner, Biblioteca biblioteca) {
        if (biblioteca.getCantidad() >= Biblioteca.CAPACIDAD_MAXIMA) {
            System.out.println("Capacidad maxima alcanzada (50 materiales).");
            return;
        }

        int tipo = leerEnteroPositivo(scanner, "Tipo de material (1 = Libro, 2 = Revista): ");
        while (tipo != 1 && tipo != 2) {
            System.out.println("Debe elegir 1 para Libro o 2 para Revista.");
            tipo = leerEnteroPositivo(scanner, "Tipo de material (1 = Libro, 2 = Revista): ");
        }

        String codigo = leerTextoNoVacio(scanner, "Ingrese el codigo: ");
        if (biblioteca.buscarPorCodigo(codigo) != null) {
            System.out.println("Error: ya existe un material con ese codigo.");
            return;
        }

        String titulo = leerTextoNoVacio(scanner, "Ingrese el titulo: ");
        int anio = leerEnteroPositivo(scanner, "Ingrese el anio: ");

        try {
            if (tipo == 1) {
                String autor = leerTextoNoVacio(scanner, "Ingrese el autor: ");
                int paginas = leerEnteroPositivo(scanner, "Ingrese el numero de paginas: ");
                Libro libro = new Libro(codigo, titulo, anio, autor, paginas);
                if (biblioteca.registrarMaterial(libro)) {
                    double porcentajeOcupacion = (biblioteca.getCantidad() * 100.0) / Biblioteca.CAPACIDAD_MAXIMA;
                    System.out.printf("Libro registrado con exito. Ocupacion: %.2f%%%n", porcentajeOcupacion);
                } else {
                    System.out.println("No se pudo registrar el libro.");
                }
            } else {
                int numero = leerEnteroPositivo(scanner, "Ingrese el numero de revista: ");
                String periodicidad = leerTextoNoVacio(scanner, "Ingrese la periodicidad: ");
                Revista revista = new Revista(codigo, titulo, anio, numero, periodicidad);
                if (biblioteca.registrarMaterial(revista)) {
                    double porcentajeOcupacion = (biblioteca.getCantidad() * 100.0) / Biblioteca.CAPACIDAD_MAXIMA;
                    System.out.printf("Revista registrada con exito. Ocupacion: %.2f%%%n", porcentajeOcupacion);
                } else {
                    System.out.println("No se pudo registrar la revista.");
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error de validacion: " + e.getMessage());
        }
    }

    private static void buscarMaterialMenu(Scanner scanner, Biblioteca biblioteca) {
        String codigo = leerTextoNoVacio(scanner, "Ingrese el codigo a buscar: ");
        Material encontrado = biblioteca.buscarPorCodigo(codigo);
        if (encontrado == null) {
            System.out.println("No se encontro ningun material con el codigo indicado.");
            return;
        }
        System.out.println(encontrado.ficha());
    }

    private static void actualizarMaterialMenu(Scanner scanner, Biblioteca biblioteca) {
        String codigo = leerTextoNoVacio(scanner, "Ingrese el codigo del material a actualizar: ");
        Material encontrado = biblioteca.buscarPorCodigo(codigo);
        if (encontrado == null) {
            System.out.println("No se encontro ningun material con ese codigo.");
            return;
        }

        String nuevoTitulo = leerTextoNoVacio(scanner, "Ingrese el nuevo titulo: ");
        int nuevoAnio = leerEnteroPositivo(scanner, "Ingrese el nuevo anio: ");

        try {
            if (biblioteca.actualizarMaterial(codigo, nuevoTitulo, nuevoAnio)) {
                System.out.println("Material actualizado correctamente.");
            } else {
                System.out.println("No se pudo actualizar el material.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error de validacion: " + e.getMessage());
        }
    }

    private static void eliminarMaterialMenu(Scanner scanner, Biblioteca biblioteca) {
        String codigo = leerTextoNoVacio(scanner, "Ingrese el codigo del material a eliminar: ");
        Material encontrado = biblioteca.buscarPorCodigo(codigo);
        if (encontrado == null) {
            System.out.println("No se encontro ningun material con ese codigo.");
            return;
        }

        System.out.println("Material encontrado: " + encontrado.ficha());
        String confirmacion;
        while (true) {
            System.out.print("Confirma eliminar este material? (s/n): ");
            confirmacion = scanner.nextLine().trim().toLowerCase();
            if (confirmacion.equals("s") || confirmacion.equals("n")) {
                break;
            }
            System.out.println("Responda unicamente con 's' o 'n'.");
        }

        if (confirmacion.equals("s")) {
            if (biblioteca.eliminarPorCodigo(codigo)) {
                System.out.println("Material eliminado correctamente.");
            } else {
                System.out.println("No se pudo eliminar el material.");
            }
        } else {
            System.out.println("Eliminacion cancelada.");
        }
    }

    private static void prestarMaterialMenu(Scanner scanner, Biblioteca biblioteca) {
        String codigo = leerTextoNoVacio(scanner, "Ingrese el codigo del material a prestar: ");
        System.out.println(biblioteca.prestarMaterial(codigo));
    }

    private static void devolverMaterialMenu(Scanner scanner, Biblioteca biblioteca) {
        String codigo = leerTextoNoVacio(scanner, "Ingrese el codigo del material a devolver: ");
        System.out.println(biblioteca.devolverMaterial(codigo));
    }

    private static String leerTextoNoVacio(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine();
            if (entrada != null && !entrada.trim().isEmpty()) {
                return entrada.trim();
            }
            System.out.println("Este campo no puede quedar vacio.");
        }
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Ingrese un numero entero.");
            }
        }
    }

    private static int leerEnteroPositivo(Scanner scanner, String mensaje) {
        while (true) {
            int valor = leerEntero(scanner, mensaje);
            if (valor > 0) {
                return valor;
            }
            System.out.println("El valor debe ser mayor que cero.");
        }
    }
}