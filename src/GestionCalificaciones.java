import java.util.Scanner;

public class GestionCalificaciones {

    private static final int MAX_ESTUDIANTES = 100;
    private static final String[] nombresEstudiantes = new String[MAX_ESTUDIANTES];
    private static final double[] notasEstudiantes = new double[MAX_ESTUDIANTES];
    private static int totalEstudiantes = 0;
    private static final Scanner scanner = new Scanner(System.in);

    // Aprendiz 1
    public static void registrarEstudiante() {
        if (totalEstudiantes >= MAX_ESTUDIANTES) {
            System.out.println("No se pueden registrar mas estudiantes.");
            return;
        }

        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = scanner.nextLine().trim();

        while (nombre.isEmpty()) {
            System.out.print("El nombre no puede estar vacio. Ingrese el nombre del estudiante: ");
            nombre = scanner.nextLine().trim();
        }

        double nota;
        while (true) {
            System.out.print("Ingrese la calificacion del estudiante (0.0 a 5.0): ");
            if (scanner.hasNextDouble()) {
                nota = scanner.nextDouble();
                scanner.nextLine();

                if (nota >= 0.0 && nota <= 5.0) {
                    break;
                }
            } else {
                scanner.nextLine();
            }

            System.out.println("Calificacion invalida. Debe estar entre 0.0 y 5.0.");
        }

        nombresEstudiantes[totalEstudiantes] = nombre;
        notasEstudiantes[totalEstudiantes] = nota;
        totalEstudiantes++;

        System.out.println("Estudiante registrado correctamente.");
    }

    // Aprendiz 2
    public static void mostrarListado() {

    }

    // Aprendiz 2
    public static void buscarEstudiante() {

    }

    // Aprendiz 3
    public static void calcularPromedio() {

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
