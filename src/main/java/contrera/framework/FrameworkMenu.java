package contrera.framework;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FrameworkMenu {

    private List<Accion> acciones = new ArrayList<>();

    public FrameworkMenu(String pathConfiguracion) {
        cargarAcciones(pathConfiguracion);
    }

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        int opcion = -1;

        while (opcion != acciones.size() + 1) {
            mostrarMenu();

            System.out.print("Ingrese su opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                if (opcion >= 1 && opcion <= acciones.size()) {
                    Accion accion = acciones.get(opcion - 1);

                    try {
                        accion.ejecutar();
                        System.out.println("La acción se ejecutó correctamente.");
                    } catch (Exception e) {
                        System.out.println("Error al ejecutar la acción: " + e.getMessage());
                    }

                } else if (opcion == acciones.size() + 1) {
                    System.out.println("Saliendo del programa...");
                } else {
                    System.out.println("Opción inválida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número.");
            }

            System.out.println();
        }

        scanner.close();
    }

    private void mostrarMenu() {
        System.out.println("Bienvenido, estas son sus opciones:");

        for (int i = 0; i < acciones.size(); i++) {
            Accion accion = acciones.get(i);

            System.out.println(
                    (i + 1) + ". " +
                            accion.nombreItemMenu() +
                            " (" + accion.descripcionItemMenu() + ")"
            );
        }

        System.out.println((acciones.size() + 1) + ". Salir");
    }

    private void cargarAcciones(String pathConfiguracion) {
        try (BufferedReader reader = new BufferedReader(new FileReader(pathConfiguracion))) {
            String linea;

            while ((linea = reader.readLine()) != null) {
                linea = linea.trim();

                if (linea.startsWith("#") || linea.isEmpty()) {
                    continue;
                }

                if (linea.startsWith("acciones:")) {
                    String clases = linea.substring("acciones:".length());
                    String[] nombresClases = clases.split(";");

                    for (String nombreClase : nombresClases) {
                        crearAccion(nombreClase.trim());
                    }
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("No se pudo leer el archivo de configuración", e);
        }
    }

    private void crearAccion(String nombreClase) {
        try {
            Class<?> clase = Class.forName(nombreClase);

            Object objeto = clase.getDeclaredConstructor().newInstance();

            if (objeto instanceof Accion) {
                acciones.add((Accion) objeto);
            } else {
                System.out.println(nombreClase + " no implementa Accion.");
            }

        } catch (Exception e) {
            System.out.println("No se pudo cargar la clase: " + nombreClase);
        }
    }
}