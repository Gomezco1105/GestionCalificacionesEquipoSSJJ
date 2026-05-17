/**
 * Calculador de Promedio - Implementa la lógica de cálculo
 * Principio SRP: Responsabilidad única de calcular promedio
 * Principio DIP: Implementa la interfaz ICalculadorPromedio
 */
public class CalculadorPromedio implements ICalculadorPromedio {

    /**
     * Calcula el promedio general de un array de calificaciones
     * @param notas Array de calificaciones de los estudiantes
     * @return El promedio de todas las notas
     * @throws IllegalArgumentException si el array está vacío
     */
    @Override
    public double calcularPromedioGeneral(double[] notas) {
        if (notas == null || notas.length == 0) {
            throw new IllegalArgumentException("No hay calificaciones para calcular el promedio");
        }

        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }

        return suma / notas.length;
    }
}

