/**
 * Interfaz para el cálculo de promedio
 * Principio ISP: Interfaz segregada y específica
 * Principio DIP: Dependencia de abstracción
 */
public interface ICalculadorPromedio {
    /**
     * Calcula el promedio general de calificaciones
     * @param notas Array de calificaciones
     * @return El promedio de las notas
     */
    double calcularPromedioGeneral(double[] notas);
}

