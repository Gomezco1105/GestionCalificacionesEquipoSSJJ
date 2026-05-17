public class GestionCalificaciones {
    private static CalculadorPromedio calculador = new CalculadorPromedio();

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