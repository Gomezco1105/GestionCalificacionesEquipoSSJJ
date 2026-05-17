public class GestionCalificaciones {
    private static RepositorioEstudiantes repositorio;
    private static ServicioCalificaciones servicioCalificaciones;

    static {
        repositorio = new RepositorioEstudiantes();
        servicioCalificaciones = new ServicioCalificaciones(repositorio);
    }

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

    }

    // Aprendiz 4
    public static void mostrarAprobados() {

    }

    public static void main(String[] args) {

        System.out.println("Bienvenidos al Sistema de Gestion Calificaciones");

    }
}