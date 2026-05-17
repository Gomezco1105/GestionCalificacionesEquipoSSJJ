/**
 * Servicio de Calificaciones - Implementa la lógica de negocio
 * Principio SRP: Responsabilidad única de cálculos sobre calificaciones
 * Principio DIP: Depende de la abstracción RepositorioEstudiantes
 */
public class ServicioCalificaciones implements IServicioCalificaciones {
    private RepositorioEstudiantes repositorio;

    public ServicioCalificaciones(RepositorioEstudiantes repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public double calcularPromedioGeneral() {
        // Implementación en el siguiente commit
        return 0.0;
    }
}

