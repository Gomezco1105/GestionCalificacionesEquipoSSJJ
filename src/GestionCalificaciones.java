import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class GestionCalificaciones {
    private static CalculadorPromedio calculador = new CalculadorPromedio();


    private static final List<Estudiante> estudiantes = new ArrayList<>();


    private static class Estudiante {
        String nombre;
        double notaFinal;

        Estudiante(String nombre, double notaFinal) {
            this.nombre = nombre;
            this.notaFinal = notaFinal;
        }

        @Override
        public String toString() {
            return "Nombre: " + nombre + ", notaFinal: " + notaFinal;
        }
    }

    // Aprendiz 1
    public static void registrarEstudiante() {

    }

    // Aprendiz 2

    public static void mostrarListado() {
        System.out.println("Listado de los estudiantes:");
        int i = 1;
        for (Estudiante e : estudiantes) {
            System.out.println(i + ". " + e.toString());
            i++;
        }
    }

    // Aprendiz 2

    public static void buscarEstudiante() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay ningun estudiante registrado para buscar.");
            return;
        }
        Scanner sc = new Scanner(System.in).useLocale(Locale.ROOT);
        System.out.print("Ingrese el nombre a buscar: ");
        String termino = sc.nextLine().trim().toLowerCase(Locale.ROOT);
        boolean encontrado = false;
        System.out.println("Resultados de la búsqueda:");
        for (Estudiante e : estudiantes) {
            if (e.nombre.toLowerCase(Locale.ROOT).contains(termino)) {
                System.out.println(e.toString());
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró ningún estudiante con ese nombre.");
        }
    }

    // Aprendiz 3
    public static void calcularPromedio() {
        try {
            // Ejemplo con notas de estudiantes
            double[] notas = {4.5, 3.8, 4.2, 3.5};
            double promedio = calculador.calcularPromedioGeneral(notas);
            System.out.println("Promedio general: " + String.format("%.2f", promedio));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Aprendiz 4
    public static void mostrarMayorNota() {

    }

    // Aprendiz 4
    public static void mostrarAprobados() {

    }

    public static void main(String[] args) {

        System.out.println("Bienvenidos al Sistema de Gestion Calificaciones");

    }
}