import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class GestionCalificaciones {
    private static final CalculadorPromedio calculador = new CalculadorPromedio();
    private static final int MAX_ESTUDIANTES = 100;
    private static final Scanner scanner = new Scanner(System.in).useLocale(Locale.ROOT);
    private static final List<Estudiante> estudiantes = new ArrayList<>();

    private static class Estudiante {
        private final String nombre;
        private final double notaFinal;

        Estudiante(String nombre, double notaFinal) {
            this.nombre = nombre;
            this.notaFinal = notaFinal;
        }

        String getNombre() {
            return nombre;
        }

        double getNotaFinal() {
            return notaFinal;
        }

        @Override
        public String toString() {
            return "Nombre: " + nombre + ", notaFinal: " + notaFinal;
        }
    }

    // Aprendiz 1
    public static void registrarEstudiante() {
        if (estudiantes.size() >= MAX_ESTUDIANTES) {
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

        estudiantes.add(new Estudiante(nombre, nota));
        System.out.println("Estudiante registrado correctamente.");
    }

    // Aprendiz 2
    public static void mostrarListado() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }

        System.out.println("Listado de los estudiantes:");
        int i = 1;
        for (Estudiante estudiante : estudiantes) {
            System.out.println(i + ". " + estudiante);
            i++;
        }
    }

    // Aprendiz 2
    public static void buscarEstudiante() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay ningun estudiante registrado para buscar.");
            return;
        }

        System.out.print("Ingrese el nombre a buscar: ");
        String termino = scanner.nextLine().trim().toLowerCase(Locale.ROOT);
        boolean encontrado = false;

        System.out.println("Resultados de la busqueda:");
        for (Estudiante estudiante : estudiantes) {
            if (estudiante.getNombre().toLowerCase(Locale.ROOT).contains(termino)) {
                System.out.println(estudiante);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontro ningun estudiante con ese nombre.");
        }
    }

    // Aprendiz 3
    public static void calcularPromedio() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados para calcular el promedio.");
            return;
        }

        double[] notas = new double[estudiantes.size()];
        for (int i = 0; i < estudiantes.size(); i++) {
            notas[i] = estudiantes.get(i).getNotaFinal();
        }

        try {
            double promedio = calculador.calcularPromedioGeneral(notas);
            System.out.println("Promedio general: " + String.format(Locale.ROOT, "%.2f", promedio));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Aprendiz 4
    public static void mostrarMayorNota() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }

        double mayorNota = estudiantes.get(0).getNotaFinal();
        for (Estudiante estudiante : estudiantes) {
            if (estudiante.getNotaFinal() > mayorNota) {
                mayorNota = estudiante.getNotaFinal();
            }
        }

        System.out.println("Estudiante(s) con la mayor nota (" + mayorNota + "):");
        for (Estudiante estudiante : estudiantes) {
            if (Double.compare(estudiante.getNotaFinal(), mayorNota) == 0) {
                System.out.println("- " + estudiante.getNombre());
            }
        }
    }

    // Aprendiz 4
    public static void mostrarAprobados() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }

        boolean hayAprobados = false;
        System.out.println("Estudiantes aprobados (nota >= 3.0):");
        for (Estudiante estudiante : estudiantes) {
            if (estudiante.getNotaFinal() >= 3.0) {
                System.out.println("- " + estudiante.getNombre() + " (" + estudiante.getNotaFinal() + ")");
                hayAprobados = true;
            }
        }

        if (!hayAprobados) {
            System.out.println("No hay estudiantes aprobados.");
        }
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("Menu principal:");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Mostrar listado");
        System.out.println("3. Buscar estudiante");
        System.out.println("4. Calcular promedio");
        System.out.println("5. Mostrar mayor nota");
        System.out.println("6. Mostrar aprobados");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    private static int leerOpcionMenu() {
        while (true) {
            if (!scanner.hasNextLine()) {
                return 0;
            }

            String entrada = scanner.nextLine().trim();
            if (entrada.isEmpty()) {
                System.out.println("Opcion invalida. Ingrese un numero del menu.");
                mostrarMenu();
                continue;
            }

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Opcion invalida. Ingrese un numero del menu.");
                mostrarMenu();
            }
        }
    }

    private static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                registrarEstudiante();
                break;
            case 2:
                mostrarListado();
                break;
            case 3:
                buscarEstudiante();
                break;
            case 4:
                calcularPromedio();
                break;
            case 5:
                mostrarMayorNota();
                break;
            case 6:
                mostrarAprobados();
                break;
            case 0:
                System.out.println("Saliendo del sistema...");
                break;
            default:
                System.out.println("Opcion invalida. Intente nuevamente.");
                break;
        }
    }

    public static void main(String[] args) {
        System.out.println("Bienvenidos al Sistema de Gestion Calificaciones");

        int opcion;
        do {
            mostrarMenu();
            opcion = leerOpcionMenu();
            ejecutarOpcion(opcion);
        } while (opcion != 0);
    }
}
