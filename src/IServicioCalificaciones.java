/**
 * Interfaz para el Servicio de Calificaciones
 * Principio ISP: Interfaz segregada con métodos específicos
 * Principio DIP: Las dependencias dependen de abstracciones
 */
public interface IServicioCalificaciones {
    /**
     * Calcula el promedio general de todos los estudiantes
     */
    double calcularPromedioGeneral();
}

