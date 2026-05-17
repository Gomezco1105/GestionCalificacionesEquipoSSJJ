import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio de Estudiantes - Gestiona el almacenamiento y acceso a estudiantes
 * Principio SRP: Responsabilidad única de gestionar el almacenamiento
 * Principio DIP: Actúa como abstracción para el acceso a datos
 */
public class RepositorioEstudiantes {
    private List<Estudiante> estudiantes;

    public RepositorioEstudiantes() {
        this.estudiantes = new ArrayList<>();
    }

    /**
     * Agrega un estudiante al repositorio
     */
    public void agregar(Estudiante estudiante) {
        if (estudiante != null) {
            estudiantes.add(estudiante);
        }
    }

    /**
     * Obtiene todos los estudiantes
     */
    public List<Estudiante> obtenerTodos() {
        return new ArrayList<>(estudiantes);
    }

    /**
     * Obtiene la cantidad de estudiantes
     */
    public int obtenerCantidad() {
        return estudiantes.size();
    }

    /**
     * Verifica si el repositorio está vacío
     */
    public boolean estaVacio() {
        return estudiantes.isEmpty();
    }
}

