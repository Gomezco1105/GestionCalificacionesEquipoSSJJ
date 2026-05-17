public class GestionCalificaciones {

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
    }

    private static final java.util.List<Estudiante> estudiantes = new java.util.ArrayList<>();

    // Aprendiz 1
    public static void registrarEstudiante() {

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

    public static void main(String[] args) {

        System.out.println("Bienvenidos al Sistema de Gestion Calificaciones");

    }
}