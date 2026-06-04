
package quiz;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GestorTareas {
 
    private static final String ARCHIVO_TAREAS = "tareas.txt";
    private static final String SEPARADOR = "|";
    private static final String TAREA_COMPLETADA = "true";
    private static final String TAREA_PENDIENTE = "false";
    private Scanner scanner;
 
    public GestorTareas() {
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
        } catch (IOException error) {
            System.out.println("Error al configurar la codificación: " + error.getMessage());
        }
        this.scanner = new Scanner(System.in, "UTF-8");
    }
    public void ejecutar() {
        int opcion;
        do {
            mostrarMenu();
            System.out.print("Selecciona una opción: ");
            opcion = Integer.parseInt(scanner.nextLine().trim());
 
            switch (opcion) {
                case 1 -> agregarTarea();
                case 2 -> mostrarTareas();
                case 3 -> completarTarea();
                case 4 -> System.out.println("\nHasta luego.");
                default -> System.out.println("\nOpción no válida. Intenta de nuevo.");
            }
        } while (opcion != 4);
 
        scanner.close();
    }
    private void mostrarMenu() {
        System.out.println("\nGESTOR DE TAREAS");
        System.out.println("====================");
        System.out.println("1. Agregar tarea");
        System.out.println("2. Mostrar tareas");
        System.out.println("3. Completar tarea");
        System.out.println("4. Salir");
    }
    private void agregarTarea() {
        System.out.print("Ingresa la nueva tarea: ");
        String nombre = scanner.nextLine().trim();
 
        if (nombre.isEmpty()) {
            System.out.println("El nombre de la tarea no puede estar vacío.");
            return;
        }
        agregarLineaAlArchivo(nombre + SEPARADOR + TAREA_PENDIENTE);
        System.out.println("\n✓ Tarea agregada: " + nombre);
    }
    private void mostrarTareas() {
        List<String[]> tareas = cargarTareas();
 
        System.out.println("\nLISTA DE TAREAS");
        System.out.println("====================");
 
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas registradas.");
            return;
        }
        for (int indice = 0; indice < tareas.size(); indice++) {
            String nombre = tareas.get(indice)[0];
            boolean estaCompleta = tareas.get(indice)[1].equals(TAREA_COMPLETADA);
            String estado = estaCompleta ? "[✅]" : "[ ]";
            System.out.println((indice + 1) + ". " + estado + " " + nombre);
        }
    }
    private void completarTarea() {
        List<String[]> tareas = cargarTareas();
 
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas registradas.");
            return;
        }
        System.out.print("Número de tarea a completar: ");
        int numero = Integer.parseInt(scanner.nextLine().trim());
 
        if (numero < 1 || numero > tareas.size()) {
            System.out.println("Número de tarea inválido.");
            return;
        }
        String[] tarea = tareas.get(numero - 1);
 
        if (tarea[1].equals(TAREA_COMPLETADA)) {
            System.out.println("La tarea ya estaba completada.");
            return;
        }
        tarea[1] = TAREA_COMPLETADA;
        reescribirArchivo(tareas);
 
        System.out.println("\n✅ Tarea #" + numero + " completada: " + tarea[0]);
    }
    private List<String[]> cargarTareas() {
        List<String[]> tareas = new ArrayList<>();
        File archivo = new File(ARCHIVO_TAREAS);
 
        if (!archivo.exists()) {
            return tareas;
        }
        try (FileReader lector = new FileReader(archivo)) {
            StringBuilder contenido = new StringBuilder();
            int caracter;
 
            while ((caracter = lector.read()) != -1) {
                contenido.append((char) caracter);
            }for (String linea : contenido.toString().split("\n")) {
                linea = linea.trim();
                if (!linea.isEmpty()) {
                  int posicionSeparador = linea.lastIndexOf(SEPARADOR);
                   if  (posicionSeparador != -1) {
                   String nombre = linea.substring(0, posicionSeparador);
                  String estado = linea.substring(posicionSeparador + 1);
                 tareas.add(new String[]{nombre, estado});
                    }
                }
            }
        } catch (IOException error) {
            System.out.println("Error al leer el archivo: " + error.getMessage());
        }
 
        return tareas;
    }
    private void agregarLineaAlArchivo(String linea) {
        try (FileWriter escritor = new FileWriter(ARCHIVO_TAREAS, true)) {
            escritor.write(linea + "\n");
        } catch (IOException error) {
            System.out.println("Error al guardar la tarea: " + error.getMessage());
        }
    }
    private void reescribirArchivo(List<String[]> tareas) {
        try (FileWriter escritor = new FileWriter(ARCHIVO_TAREAS, false)) {
            for (String[] tarea : tareas) {
                escritor.write(tarea[0] + SEPARADOR + tarea[1] + "\n");
            }
        } catch (IOException error) {
            System.out.println("Error al actualizar el archivo: " + error.getMessage());
        }
        
                             
    }
}